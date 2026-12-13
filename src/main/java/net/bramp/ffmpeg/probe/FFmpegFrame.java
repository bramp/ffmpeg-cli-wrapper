package net.bramp.ffmpeg.probe;

import net.bramp.ffmpeg.shared.CodecType;

/** Represents a decoded frame from an FFprobe result. */
public class FFmpegFrame implements FFmpegFrameOrPacket {
  /**
   * @deprecated Use {@link #getMediaType()} instead.
   */
  @Deprecated public CodecType media_type;

  /**
   * @deprecated Use {@link #getStreamIndex()} instead.
   */
  @Deprecated public int stream_index;

  /**
   * @deprecated Use {@link #getKeyFrame()} instead.
   */
  @Deprecated public int key_frame;

  /**
   * @deprecated Use {@link #getPktPts()} instead.
   */
  @Deprecated public long pkt_pts;

  /**
   * @deprecated Use {@link #getPktPtsTime()} instead.
   */
  @Deprecated public double pkt_pts_time;

  /**
   * @deprecated Use {@link #getPktDts()} instead.
   */
  @Deprecated public long pkt_dts;

  /**
   * @deprecated Use {@link #getPktDtsTime()} instead.
   */
  @Deprecated public double pkt_dts_time;

  /**
   * @deprecated Use {@link #getBestEffortTimestamp()} instead.
   */
  @Deprecated public long best_effort_timestamp;

  /**
   * @deprecated Use {@link #getBestEffortTimestampTime()} instead.
   */
  @Deprecated public float best_effort_timestamp_time;

  /**
   * @deprecated Use {@link #getPktDuration()} instead.
   */
  @Deprecated public long pkt_duration;

  /**
   * @deprecated Use {@link #getPktDurationTime()} instead.
   */
  @Deprecated public float pkt_duration_time;

  /**
   * @deprecated Use {@link #getPktPos()} instead.
   */
  @Deprecated public long pkt_pos;

  /**
   * @deprecated Use {@link #getPktSize()} instead.
   */
  @Deprecated public long pkt_size;

  /**
   * @deprecated Use {@link #getSampleFmt()} instead.
   */
  @Deprecated public String sample_fmt;

  /**
   * @deprecated Use {@link #getNbSamples()} instead.
   */
  @Deprecated public int nb_samples;

  /**
   * @deprecated Use {@link #getChannels()} instead.
   */
  @Deprecated public int channels;

  /**
   * @deprecated Use {@link #getChannelLayout()} instead.
   */
  @Deprecated public String channel_layout;

  public CodecType getMediaType() {
    return media_type;
  }

  public int getStreamIndex() {
    return stream_index;
  }

  public int getKeyFrame() {
    return key_frame;
  }

  public long getPktPts() {
    return pkt_pts;
  }

  public double getPktPtsTime() {
    return pkt_pts_time;
  }

  public long getPktDts() {
    return pkt_dts;
  }

  public double getPktDtsTime() {
    return pkt_dts_time;
  }

  public long getBestEffortTimestamp() {
    return best_effort_timestamp;
  }

  public float getBestEffortTimestampTime() {
    return best_effort_timestamp_time;
  }

  public long getPktDuration() {
    return pkt_duration;
  }

  public float getPktDurationTime() {
    return pkt_duration_time;
  }

  public long getPktPos() {
    return pkt_pos;
  }

  public long getPktSize() {
    return pkt_size;
  }

  public String getSampleFmt() {
    return sample_fmt;
  }

  public int getNbSamples() {
    return nb_samples;
  }

  public int getChannels() {
    return channels;
  }

  public String getChannelLayout() {
    return channel_layout;
  }
}
