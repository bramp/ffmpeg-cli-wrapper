package net.bramp.ffmpeg.probe;

/** Represents a chapter entry in an FFprobe result. */
public class FFmpegChapter {
  /**
   * Chapter identifier.
   *
   * @deprecated Use {@link #getId()} instead.
   */
  @Deprecated public long id;

  /**
   * Time base used for chapter timestamps.
   *
   * @deprecated Use {@link #getTimeBase()} instead.
   */
  @Deprecated public String time_base;

  /**
   * Chapter start timestamp in time base units.
   *
   * @deprecated Use {@link #getStart()} instead.
   */
  @Deprecated public long start;

  /**
   * Chapter start time in seconds.
   *
   * @deprecated Use {@link #getStartTime()} instead.
   */
  @Deprecated public String start_time;

  /**
   * Chapter end timestamp in time base units.
   *
   * @deprecated Use {@link #getEnd()} instead.
   */
  @Deprecated public long end;

  /**
   * Chapter end time in seconds.
   *
   * @deprecated Use {@link #getEndTime()} instead.
   */
  @Deprecated public String end_time;

  /**
   * Metadata tags associated with this chapter.
   *
   * @deprecated Use {@link #getTags()} instead.
   */
  @Deprecated public FFmpegChapterTag tags;

  public long getId() {
    return id;
  }

  public String getTimeBase() {
    return time_base;
  }

  public long getStart() {
    return start;
  }

  public String getStartTime() {
    return start_time;
  }

  public long getEnd() {
    return end;
  }

  public String getEndTime() {
    return end_time;
  }

  public FFmpegChapterTag getTags() {
    return tags;
  }
}
