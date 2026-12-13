package net.bramp.ffmpeg.probe;

import java.io.Serializable;

/** Represents an error returned by FFprobe. */
public class FFmpegError implements Serializable {
  private static final long serialVersionUID = 1L;

  /**
   * FFprobe error code.
   *
   * @deprecated Use {@link #getCode()} instead.
   */
  @Deprecated public int code;

  /**
   * Human-readable error message.
   *
   * @deprecated Use {@link #getString()} instead.
   */
  @Deprecated public String string;

  public int getCode() {
    return code;
  }

  public String getString() {
    return string;
  }
}
