package net.bramp.ffmpeg.probe;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import net.bramp.ffmpeg.shared.CodecType;
import org.apache.commons.lang3.math.Fraction;

/** Represents a media stream from an FFprobe result. */
public class FFmpegStream {
  /**
   * Zero-based stream index.
   *
   * @deprecated Use {@link #getIndex()} instead.
   */
  @Deprecated public int index;

  /**
   * Short codec name.
   *
   * @deprecated Use {@link #getCodecName()} instead.
   */
  @Deprecated public String codec_name;

  /**
   * Long descriptive codec name.
   *
   * @deprecated Use {@link #getCodecLongName()} instead.
   */
  @Deprecated public String codec_long_name;

  /**
   * Codec profile.
   *
   * @deprecated Use {@link #getProfile()} instead.
   */
  @Deprecated public String profile;

  /**
   * Media codec type.
   *
   * @deprecated Use {@link #getCodecType()} instead.
   */
  @Deprecated public CodecType codec_type;

  /**
   * Codec time base.
   *
   * @deprecated Use {@link #getCodecTimeBase()} instead.
   */
  @Deprecated public Fraction codec_time_base;

  /**
   * Codec tag as a string.
   *
   * @deprecated Use {@link #getCodecTagString()} instead.
   */
  @Deprecated public String codec_tag_string;

  /**
   * Codec tag as a hexadecimal string.
   *
   * @deprecated Use {@link #getCodecTag()} instead.
   */
  @Deprecated public String codec_tag;

  /**
   * Video width in pixels.
   *
   * @deprecated Use {@link #getWidth()} instead.
   */
  @Deprecated public int width;

  /**
   * Video height in pixels.
   *
   * @deprecated Use {@link #getHeight()} instead.
   */
  @Deprecated public int height;

  /**
   * Number of B-frames or B-frame flag.
   *
   * @deprecated Use {@link #getHasBFrames()} instead.
   */
  @Deprecated public int has_b_frames;

  /**
   * Sample aspect ratio.
   *
   * @deprecated Use {@link #getSampleAspectRatio()} instead.
   */
  @Deprecated public String sample_aspect_ratio; // TODO: Change to a Ratio/Fraction object

  /**
   * Display aspect ratio.
   *
   * @deprecated Use {@link #getDisplayAspectRatio()} instead.
   */
  @Deprecated public String display_aspect_ratio;

  /**
   * Video pixel format.
   *
   * @deprecated Use {@link #getPixFmt()} instead.
   */
  @Deprecated public String pix_fmt;

  /**
   * Codec level.
   *
   * @deprecated Use {@link #getLevel()} instead.
   */
  @Deprecated public int level;

  /**
   * Chroma sample location.
   *
   * @deprecated Use {@link #getChromaLocation()} instead.
   */
  @Deprecated public String chroma_location;

  /**
   * Number of reference frames.
   *
   * @deprecated Use {@link #getRefs()} instead.
   */
  @Deprecated public int refs;

  /**
   * Whether the stream uses AVC format.
   *
   * @deprecated Use {@link #getIsAvc()} instead.
   */
  @Deprecated public String is_avc;

  /**
   * NAL unit length size.
   *
   * @deprecated Use {@link #getNalLengthSize()} instead.
   */
  @Deprecated public String nal_length_size;

  /**
   * Format-specific stream identifier.
   *
   * @deprecated Use {@link #getId()} instead.
   */
  @Deprecated public String id;

  /**
   * Real base frame rate of the stream.
   *
   * @deprecated Use {@link #getRFrameRate()} instead.
   */
  @Deprecated public Fraction r_frame_rate;

  /**
   * Average frame rate of the stream.
   *
   * @deprecated Use {@link #getAvgFrameRate()} instead.
   */
  @Deprecated public Fraction avg_frame_rate;

  /**
   * Stream time base.
   *
   * @deprecated Use {@link #getTimeBase()} instead.
   */
  @Deprecated public Fraction time_base;

  /**
   * Stream start presentation timestamp.
   *
   * @deprecated Use {@link #getStartPts()} instead.
   */
  @Deprecated public long start_pts;

  /**
   * Stream start time in seconds.
   *
   * @deprecated Use {@link #getStartTime()} instead.
   */
  @Deprecated public double start_time;

  /**
   * Stream duration in time base units.
   *
   * @deprecated Use {@link #getDurationTs()} instead.
   */
  @Deprecated public long duration_ts;

  /**
   * Stream duration in seconds.
   *
   * @deprecated Use {@link #getDuration()} instead.
   */
  @Deprecated public double duration;

  /**
   * Stream bit rate in bits per second.
   *
   * @deprecated Use {@link #getBitRate()} instead.
   */
  @Deprecated public long bit_rate;

  /**
   * Maximum stream bit rate in bits per second.
   *
   * @deprecated Use {@link #getMaxBitRate()} instead.
   */
  @Deprecated public long max_bit_rate;

  /**
   * Number of bits per raw sample.
   *
   * @deprecated Use {@link #getBitsPerRawSample()} instead.
   */
  @Deprecated public int bits_per_raw_sample;

  /**
   * Number of bits per sample.
   *
   * @deprecated Use {@link #getBitsPerSample()} instead.
   */
  @Deprecated public int bits_per_sample;

  /**
   * Number of frames in the stream.
   *
   * @deprecated Use {@link #getNbFrames()} instead.
   */
  @Deprecated public long nb_frames;

  /**
   * Audio sample format.
   *
   * @deprecated Use {@link #getSampleFmt()} instead.
   */
  @Deprecated public String sample_fmt;

  /**
   * Audio sample rate in Hz.
   *
   * @deprecated Use {@link #getSampleRate()} instead.
   */
  @Deprecated public int sample_rate;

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

  /**
   * Video color range.
   *
   * @deprecated Use {@link #getColorRange()} instead.
   */
  @Deprecated public String color_range;

  /**
   * Video color space.
   *
   * @deprecated Use {@link #getColorSpace()} instead.
   */
  @Deprecated public String color_space;

  /**
   * Video color transfer characteristics.
   *
   * @deprecated Use {@link #getColorTransfer()} instead.
   */
  @Deprecated public String color_transfer;

  /**
   * Video color primaries.
   *
   * @deprecated Use {@link #getColorPrimaries()} instead.
   */
  @Deprecated public String color_primaries;

  /**
   * Stream disposition flags.
   *
   * @deprecated Use {@link #getDisposition()} instead.
   */
  @Deprecated public FFmpegDisposition disposition;

  // TODO: Make Map immutable
  /**
   * Stream metadata tags.
   *
   * @deprecated Use {@link #getTags()} instead.
   */
  @Deprecated public Map<String, String> tags;

  // TODO: Convert array to immutable List
  /**
   * Side data entries associated with this stream.
   *
   * @deprecated Use {@link #getSideDataList()} instead.
   */
  @Deprecated public SideData[] side_data_list;

  public int getIndex() {
    return index;
  }

  public String getCodecName() {
    return codec_name;
  }

  public String getCodecLongName() {
    return codec_long_name;
  }

  public String getProfile() {
    return profile;
  }

  public CodecType getCodecType() {
    return codec_type;
  }

  public Fraction getCodecTimeBase() {
    return codec_time_base;
  }

  public String getCodecTagString() {
    return codec_tag_string;
  }

  public String getCodecTag() {
    return codec_tag;
  }

  public int getWidth() {
    return width;
  }

  public int getHeight() {
    return height;
  }

  public int getHasBFrames() {
    return has_b_frames;
  }

  public String getSampleAspectRatio() {
    return sample_aspect_ratio;
  }

  public String getDisplayAspectRatio() {
    return display_aspect_ratio;
  }

  public String getPixFmt() {
    return pix_fmt;
  }

  public int getLevel() {
    return level;
  }

  public String getChromaLocation() {
    return chroma_location;
  }

  public int getRefs() {
    return refs;
  }

  public String getIsAvc() {
    return is_avc;
  }

  public String getNalLengthSize() {
    return nal_length_size;
  }

  public String getId() {
    return id;
  }

  public Fraction getRFrameRate() {
    return r_frame_rate;
  }

  public Fraction getAvgFrameRate() {
    return avg_frame_rate;
  }

  public Fraction getTimeBase() {
    return time_base;
  }

  public long getStartPts() {
    return start_pts;
  }

  public double getStartTime() {
    return start_time;
  }

  public long getDurationTs() {
    return duration_ts;
  }

  public double getDuration() {
    return duration;
  }

  public long getBitRate() {
    return bit_rate;
  }

  public long getMaxBitRate() {
    return max_bit_rate;
  }

  public int getBitsPerRawSample() {
    return bits_per_raw_sample;
  }

  public int getBitsPerSample() {
    return bits_per_sample;
  }

  public long getNbFrames() {
    return nb_frames;
  }

  public String getSampleFmt() {
    return sample_fmt;
  }

  public int getSampleRate() {
    return sample_rate;
  }

  public int getChannels() {
    return channels;
  }

  public String getChannelLayout() {
    return channel_layout;
  }

  public String getColorRange() {
    return color_range;
  }

  public String getColorSpace() {
    return color_space;
  }

  public String getColorTransfer() {
    return color_transfer;
  }

  public String getColorPrimaries() {
    return color_primaries;
  }

  public FFmpegDisposition getDisposition() {
    return disposition;
  }

  public Map<String, String> getTags() {
    return ImmutableMap.copyOf(tags);
  }

  /** Returns the list of side data associated with this stream. */
  public List<SideData> getSideDataList() {
    if (side_data_list == null) {
      return Collections.emptyList();
    }

    return ImmutableList.copyOf(side_data_list);
  }

  /** Represents side data associated with an FFprobe stream. */
  public static class SideData {
    /**
     * Type of side data.
     *
     * @deprecated Use {@link #getSideDataType()} instead.
     */
    @Deprecated public String side_data_type;

    /**
     * Display matrix string.
     *
     * @deprecated Use {@link #getDisplaymatrix()} instead.
     */
    @Deprecated public String displaymatrix;

    /**
     * Display rotation in degrees.
     *
     * @deprecated Use {@link #getRotation()} instead.
     */
    @Deprecated public int rotation;

    public String getSideDataType() {
      return side_data_type;
    }

    public String getDisplaymatrix() {
      return displaymatrix;
    }

    public int getRotation() {
      return rotation;
    }
  }
}
