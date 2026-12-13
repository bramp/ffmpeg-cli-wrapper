package net.bramp.ffmpeg.probe;

import net.bramp.ffmpeg.shared.CodecType;

/** Represents a decoded frame from an FFprobe result. */
public class FFmpegFrame implements FFmpegFrameOrPacket {
  /**
   * Media type of the frame.
   *
   * @deprecated Use {@link #getMediaType()} instead.
   */
  @Deprecated public CodecType media_type;

  /**
   * Index of the stream this frame belongs to.
   *
   * @deprecated Use {@link #getStreamIndex()} instead.
   */
  @Deprecated public int stream_index;

  /**
   * Whether this frame is a key frame (1 if key frame, 0 otherwise).
   *
   * @deprecated Use {@link #getKeyFrame()} instead.
   */
  @Deprecated public int key_frame;

  /**
   * Packet presentation timestamp.
   *
   * @deprecated Use {@link #getPktPts()} instead.
   */
  @Deprecated public long pkt_pts;

  /**
   * Packet presentation timestamp in seconds.
   *
   * @deprecated Use {@link #getPktPtsTime()} instead.
   */
  @Deprecated public double pkt_pts_time;

  /**
   * Packet decoding timestamp.
   *
   * @deprecated Use {@link #getPktDts()} instead.
   */
  @Deprecated public long pkt_dts;

  /**
   * Packet decoding timestamp in seconds.
   *
   * @deprecated Use {@link #getPktDtsTime()} instead.
   */
  @Deprecated public double pkt_dts_time;

  /**
   * Best-effort timestamp estimated by FFmpeg.
   *
   * @deprecated Use {@link #getBestEffortTimestamp()} instead.
   */
  @Deprecated public long best_effort_timestamp;

  /**
   * Best-effort timestamp in seconds.
   *
   * @deprecated Use {@link #getBestEffortTimestampTime()} instead.
   */
  @Deprecated public float best_effort_timestamp_time;

  /**
   * Packet duration in time base units.
   *
   * @deprecated Use {@link #getPktDuration()} instead.
   */
  @Deprecated public long pkt_duration;

  /**
   * Packet duration in seconds.
   *
   * @deprecated Use {@link #getPktDurationTime()} instead.
   */
  @Deprecated public float pkt_duration_time;

  /**
   * Byte position of the packet in the stream.
   *
   * @deprecated Use {@link #getPktPos()} instead.
   */
  @Deprecated public long pkt_pos;

  /**
   * Size of the packet in bytes.
   *
   * @deprecated Use {@link #getPktSize()} instead.
   */
  @Deprecated public long pkt_size;

  /**
   * Audio sample format.
   *
   * @deprecated Use {@link #getSampleFmt()} instead.
   */
  @Deprecated public String sample_fmt;

  /**
   * Number of audio samples in this frame.
   *
   * @deprecated Use {@link #getNbSamples()} instead.
   */
  @Deprecated public int nb_samples;

  /**
   * Number of audio channels.
   *
   * @deprecated Use {@link #getChannels()} instead.
   */
  @Deprecated public int channels;

  /**
   * Audio channel layout.
   *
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
