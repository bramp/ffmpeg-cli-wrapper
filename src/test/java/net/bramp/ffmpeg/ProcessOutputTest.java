package net.bramp.ffmpeg;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.read.ListAppender;
import java.io.IOException;
import java.io.Writer;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.junit.Test;
import org.slf4j.LoggerFactory;

/** Exercise both OS pipes without depending on a particular version of FFmpeg. */
public class ProcessOutputTest {
  private static final String DIAGNOSTICS = "diagnostic\rnext\nlast line";
  private static final String LARGE = "0123456789abcdef".repeat(32768);

  public static class Child {
    public static void main(String[] args) throws InterruptedException {
      String mode = args[0];
      if (mode.equals("-version")) {
        System.out.println("ffprobe version test");
      } else if (mode.equals("hang")) {
        System.out.close();
        Thread.sleep(30000);
      } else if (mode.equals("probe")) {
        System.err.print(LARGE);
        System.out.print("{\"format\":{\"filename\":\"movie.mp4\"}}");
      } else if (mode.equals("failure")) {
        System.err.print("details");
        System.out.print("{\"error\":{\"code\":-2,\"string\":\"missing\"}}");
        System.exit(1);
      } else {
        System.err.print(mode.equals("large") ? LARGE : DIAGNOSTICS);
        System.out.print("result");
      }
    }
  }

  private static Process child(List<String> args) throws IOException {
    return new RunProcessFunction()
        .run(
            List.of(
                Path.of(System.getProperty("java.home"), "bin", "java").toString(),
                "-cp",
                System.getProperty("java.class.path"),
                Child.class.getName(),
                args.get(1)));
  }

  @Test(timeout = 15000)
  public void keepsCustomStreamsSeparateAndPreservesLineEndings() throws IOException {
    FFcommon wrapper = new FFcommon("test", ProcessOutputTest::child) {};
    StringBuilder out = new StringBuilder();
    StringBuilder err = new StringBuilder();
    wrapper.setProcessOutputStream(out);
    wrapper.setProcessErrorStream(err);
    wrapper.run(List.of("both"));
    assertEquals("result", out.toString());
    assertEquals(DIAGNOSTICS, err.toString());
  }

  @Test(timeout = 15000)
  public void drainsLargeStderrBeforeReadingProbeJson() throws IOException {
    FFprobe probe = new FFprobe(ProcessOutputTest::child);
    StringBuilder err = new StringBuilder();
    probe.setProcessErrorStream(err);
    assertEquals("movie.mp4", probe.probe(List.of("probe")).getFormat().getFilename());
    assertEquals(LARGE.length(), err.length());
    assertTrue(LARGE.contentEquals(err));
  }

  @Test(timeout = 15000)
  public void preservesStructuredProbeErrors() {
    FFprobe probe = new FFprobe("test", ProcessOutputTest::child);
    StringBuilder err = new StringBuilder();
    probe.setProcessErrorStream(err);
    FFmpegException failure =
        assertThrows(FFmpegException.class, () -> probe.probe(List.of("failure")));
    assertEquals(-2, failure.getError().getCode());
    assertEquals("details", err.toString());
  }

  @Test(timeout = 15000)
  public void logsStderrByDefaultIncludingTheUnterminatedLine() throws IOException {
    Logger logger = (Logger) LoggerFactory.getLogger(FFcommon.class);
    ListAppender<ILoggingEvent> events = new ListAppender<>();
    events.start();
    logger.addAppender(events);
    try {
      FFcommon wrapper = new FFcommon("test", ProcessOutputTest::child) {};
      wrapper.setProcessOutputStream(new StringBuilder());
      wrapper.run(List.of("both"));
      assertEquals(3, events.list.size());
      assertEquals("diagnostic", events.list.get(0).getFormattedMessage());
      assertEquals("next", events.list.get(1).getFormattedMessage());
      assertEquals("last line", events.list.get(2).getFormattedMessage());
      wrapper.setProcessErrorStream(new StringBuilder());
      wrapper.run(List.of("both"));
      assertEquals(3, events.list.size());
    } finally {
      logger.detachAppender(events);
      events.stop();
    }
  }

  @Test(timeout = 15000)
  public void stopsChildThatKeepsStderrOpenAfterStdoutCloses() throws Exception {
    Process process = child(List.of("test", "hang"));
    try {
      FFcommon wrapper = new FFcommon("test", args -> process) {};
      IOException failure = assertThrows(IOException.class, () -> wrapper.run(List.of("hang")));
      assertTrue(failure.getCause() instanceof TimeoutException);
      assertTrue(process.waitFor(5, TimeUnit.SECONDS));
    } finally {
      process.destroyForcibly();
    }
  }

  @Test(timeout = 15000)
  public void failingErrorSinkDoesNotLeaveTheChildBlocked() {
    FFcommon wrapper = new FFcommon("test", ProcessOutputTest::child) {};
    wrapper.setProcessOutputStream(new StringBuilder());
    wrapper.setProcessErrorStream(
        new Writer() {
          @Override
          public void write(char[] chars, int offset, int length) throws IOException {
            throw new IOException("sink failed");
          }

          @Override
          public void flush() {}

          @Override
          public void close() {}
        });
    IOException failure = assertThrows(IOException.class, () -> wrapper.run(List.of("large")));
    assertEquals("sink failed", failure.getMessage());
  }
}
