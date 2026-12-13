package net.bramp.ffmpeg.probe;

/** Represents tags associated with an FFprobe chapter. */
public class FFmpegChapterTag {
  /**
   * Chapter title.
   *
   * @deprecated Use {@link #getTitle()} instead.
   */
  @Deprecated public String title;

  public String getTitle() {
    return title;
  }
}
