package net.bramp.ffmpeg;

import static com.google.common.base.Preconditions.checkNotNull;

import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.google.common.collect.ImmutableList;
import com.google.common.io.CharStreams;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.bramp.ffmpeg.io.ProcessUtils;
import net.bramp.ffmpeg.probe.FFmpegError;
import net.bramp.ffmpeg.probe.FFmpegProbeResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Private class to contain common methods for both FFmpeg and FFprobe. */
abstract class FFcommon {
  private static final Logger LOG = LoggerFactory.getLogger(FFcommon.class);

  /** Path to the binary (e.g. /usr/bin/ffmpeg). */
  final String path;

  /** Function to run FFmpeg. We define it like this so we can swap it out (during testing). */
  final ProcessFunction runFunc;

  /** Version string. */
  String version = null;

  /** Destination for stdout when running a command without a parser. */
  Appendable processOutputStream = System.out;

  /** If unset, log stderr line by line. */
  @Nullable Appendable processErrorStream;

  public FFcommon(@Nonnull String path) {
    this(path, new RunProcessFunction());
  }

  protected FFcommon(@Nonnull String path, @Nonnull ProcessFunction runFunction) {
    Preconditions.checkArgument(!Strings.isNullOrEmpty(path));
    this.runFunc = checkNotNull(runFunction);
    this.path = path;
  }

  public void setProcessOutputStream(@Nonnull Appendable processOutputStream) {
    Preconditions.checkNotNull(processOutputStream);
    this.processOutputStream = processOutputStream;
  }

  /**
   * Redirects stderr to the supplied destination instead of SLF4J. The destination is written on a
   * separate thread and remains open after the command finishes.
   */
  public void setProcessErrorStream(@Nonnull Appendable processErrorStream) {
    Preconditions.checkNotNull(processErrorStream);
    this.processErrorStream = processErrorStream;
  }

  private BufferedReader wrapInReader(final InputStream inputStream) {
    return new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
  }

  protected BufferedReader wrapInReader(Process p) {
    return wrapInReader(p.getInputStream());
  }

  protected BufferedReader wrapErrorInReader(Process p) {
    return wrapInReader(p.getErrorStream());
  }

  private void drainErrors(Process process, @Nullable Appendable destination) throws IOException {
    try (BufferedReader errors = wrapErrorInReader(process)) {
      if (destination != null) {
        CharStreams.copy(errors, destination);
      } else {
        String line;
        while ((line = errors.readLine()) != null) {
          LOG.info("{}", line);
        }
      }
    }
  }

  @FunctionalInterface
  interface OutputReader<T> {
    T read(BufferedReader stdout) throws IOException;
  }

  @FunctionalInterface
  interface ExitCheck<T> {
    void check(Process process, T result) throws IOException;
  }

  final <T> T readProcess(List<String> command, OutputReader<T> reader) throws IOException {
    return readProcess(command, reader, (process, result) -> throwOnError(process));
  }

  // Every command needs both pipes drained, including version checks and metadata queries.
  // A busy stderr can otherwise fill its pipe before the child produces any stdout.
  final <T> T readProcess(List<String> command, OutputReader<T> reader, ExitCheck<T> check)
      throws IOException {
    Process process = runFunc.run(command);
    Appendable destination = processErrorStream;
    FutureTask<Void> errors =
        new FutureTask<>(
            () -> {
              try {
                drainErrors(process, destination);
              } catch (IOException | RuntimeException failure) {
                // Stop a child that would otherwise block writing to a failed sink.
                process.destroyForcibly();
                throw failure;
              }
              return null;
            });
    try (BufferedReader stdout = wrapInReader(process)) {
      Thread worker = new Thread(errors, "ffmpeg-stderr");
      worker.setDaemon(true);
      worker.start();
      T result = reader.read(stdout);
      try {
        // Once stdout ends, don't let an open stderr bypass the process exit timeout.
        errors.get(1, TimeUnit.SECONDS);
      } catch (TimeoutException e) {
        process.destroyForcibly();
        throw new IOException("Timed out reading stderr from " + path, e);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        throw new IOException("Interrupted while reading stderr from " + path, e);
      } catch (ExecutionException e) {
        if (e.getCause() instanceof IOException) {
          throw (IOException) e.getCause();
        }
        throw new IOException("Could not read stderr from " + path, e.getCause());
      }
      check.check(process, result);
      return result;
    } finally {
      process.destroy();
      errors.cancel(true);
    }
  }

  protected void throwOnError(Process p) throws IOException {
    try {
      if (ProcessUtils.waitForWithTimeout(p, 1, TimeUnit.SECONDS) != 0) {
        // TODO: Parse the error
        throw new IOException(path + " returned non-zero exit status. Check stderr.");
      }
    } catch (TimeoutException e) {
      throw new IOException("Timed out waiting for " + path + " to finish.");
    }
  }

  protected void throwOnError(Process p, FFmpegProbeResult result) throws IOException {
    try {
      if (ProcessUtils.waitForWithTimeout(p, 1, TimeUnit.SECONDS) != 0) {
        // TODO: Parse the error
        final FFmpegError ffmpegError = null == result ? null : result.getError();
        throw new FFmpegException(
            path + " returned non-zero exit status. Check stderr.", ffmpegError);
      }
    } catch (TimeoutException e) {
      throw new IOException("Timed out waiting for " + path + " to finish.");
    }
  }

  /**
   * Returns the version string for this binary.
   *
   * @return the version string.
   * @throws IOException If there is an error capturing output from the binary.
   */
  public synchronized @Nonnull String version() throws IOException {
    if (this.version == null) {
      this.version =
          readProcess(
              ImmutableList.of(path, "-version"),
              r -> {
                String line = r.readLine();
                CharStreams.copy(r, CharStreams.nullWriter()); // Throw away rest of the output
                return line;
              });
    }
    return version;
  }

  public String getPath() {
    return path;
  }

  /**
   * Returns the full path to the binary with arguments appended.
   *
   * @param args The arguments to pass to the binary.
   * @return The full path and arguments to execute the binary.
   * @throws IOException If there is an error capturing output from the binary
   */
  public List<String> path(List<String> args) throws IOException {
    return ImmutableList.<String>builder().add(path).addAll(args).build();
  }

  /**
   * Runs the binary (ffmpeg) with the supplied args. Blocking until finished.
   *
   * @param args The arguments to pass to the binary.
   * @throws IOException If there is a problem executing the binary.
   */
  public void run(List<String> args) throws IOException {
    checkNotNull(args);

    readProcess(path(args), stdout -> CharStreams.copy(stdout, processOutputStream));
  }
}
