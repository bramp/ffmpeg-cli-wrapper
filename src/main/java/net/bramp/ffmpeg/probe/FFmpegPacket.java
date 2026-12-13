package net.bramp.ffmpeg.probe;

import net.bramp.ffmpeg.shared.CodecType;

/** Represents a demuxed packet from an FFprobe result. */
public class FFmpegPacket implements FFmpegFrameOrPacket {
  /**
   * Codec type of the packet.
   *
   * @deprecated Use {@link #getCodecType()} instead.
   */
  @Deprecated public CodecType codec_type;

  /**
   * Index of the stream this packet belongs to.
   *
   * @deprecated Use {@link #getStreamIndex()} instead.
   */
  @Deprecated public int stream_index;

  /**
   * Presentation timestamp.
   *
   * @deprecated Use {@link #getPts()} instead.
   */
  @Deprecated public long pts;

  /**
   * Presentation timestamp in seconds.
   *
   * @deprecated Use {@link #getPtsTime()} instead.
   */
  @Deprecated public double pts_time;

  /**
   * Decoding timestamp.
   *
   * @deprecated Use {@link #getDts()} instead.
   */
  @Deprecated public long dts;

  /**
   * Decoding timestamp in seconds.
   *
   * @deprecated Use {@link #getDtsTime()} instead.
   */
  @Deprecated public double dts_time;

  /**
   * Packet duration in time base units.
   *
   * @deprecated Use {@link #getDuration()} instead.
   */
  @Deprecated public long duration;

  /**
   * Packet duration in seconds.
   *
   * @deprecated Use {@link #getDurationTime()} instead.
   */
  @Deprecated public float duration_time;

  /**
   * Packet size in bytes.
   *
   * @deprecated Use {@link #getSize()} instead.
   */
  @Deprecated public String size;

  /**
   * Byte position of the packet in the stream.
   *
   * @deprecated Use {@link #getPos()} instead.
   */
  @Deprecated public String pos;

  /**
   * Packet flags.
   *
   * @deprecated Use {@link #getFlags()} instead.
   */
  @Deprecated public String flags;

  public CodecType getCodecType() {
    return codec_type;
  }

  public int getStreamIndex() {
    return stream_index;
  }

  public long getPts() {
    return pts;
  }

  public double getPtsTime() {
    return pts_time;
  }

  public long getDts() {
    return dts;
  }

  public double getDtsTime() {
    return dts_time;
  }

  public long getDuration() {
    return duration;
  }

  public float getDurationTime() {
    return duration_time;
  }

  public String getSize() {
    return size;
  }

  public String getPos() {
    return pos;
  }

  public String getFlags() {
    return flags;
  }
}
