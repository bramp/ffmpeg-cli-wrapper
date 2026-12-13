package net.bramp.ffmpeg.probe;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import net.bramp.ffmpeg.adapter.BooleanTypeAdapter;

/** Represents the AV_DISPOSITION_* fields. */
public class FFmpegDisposition {
  /**
   * Whether this stream is the default stream.
   *
   * @deprecated Use {@link #isDefault()} instead.
   */
  @Deprecated
  @SerializedName("default")
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean _default;

  /**
   * Whether this stream is a dub.
   *
   * @deprecated Use {@link #isDub()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean dub;

  /**
   * Whether this stream is in the original language.
   *
   * @deprecated Use {@link #isOriginal()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean original;

  /**
   * Whether this stream is a commentary track.
   *
   * @deprecated Use {@link #isComment()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean comment;

  /**
   * Whether this stream contains lyrics.
   *
   * @deprecated Use {@link #isLyrics()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean lyrics;

  /**
   * Whether this stream is a karaoke track.
   *
   * @deprecated Use {@link #isKaraoke()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean karaoke;

  /**
   * Whether this stream is forced.
   *
   * @deprecated Use {@link #isForced()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean forced;

  /**
   * Whether this stream is intended for the hearing impaired.
   *
   * @deprecated Use {@link #isHearingImpaired()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean hearing_impaired;

  /**
   * Whether this stream is intended for the visually impaired.
   *
   * @deprecated Use {@link #isVisualImpaired()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean visual_impaired;

  /**
   * Whether this stream contains clean effects without dialogue.
   *
   * @deprecated Use {@link #isCleanEffects()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean clean_effects;

  /**
   * Whether this stream is an attached picture (such as album art).
   *
   * @deprecated Use {@link #isAttachedPic()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean attached_pic;

  /**
   * Whether this stream contains timed thumbnails.
   *
   * @deprecated Use {@link #isTimedThumbnails()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean timed_thumbnails;

  /**
   * Whether this stream is non-diegetic audio.
   *
   * @deprecated Use {@link #isNonDiegetic()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean non_diegetic;

  /**
   * Whether this stream contains captions.
   *
   * @deprecated Use {@link #isCaptions()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean captions;

  /**
   * Whether this stream contains audio descriptions.
   *
   * @deprecated Use {@link #isDescriptions()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean descriptions;

  /**
   * Whether this stream contains metadata.
   *
   * @deprecated Use {@link #isMetadata()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean metadata;

  /**
   * Whether this stream depends on another stream.
   *
   * @deprecated Use {@link #isDependent()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean dependent;

  /**
   * Whether this stream is a still image.
   *
   * @deprecated Use {@link #isStillImage()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean still_image;

  public boolean isDefault() {
    return _default;
  }

  public boolean isDub() {
    return dub;
  }

  public boolean isOriginal() {
    return original;
  }

  public boolean isComment() {
    return comment;
  }

  public boolean isLyrics() {
    return lyrics;
  }

  public boolean isKaraoke() {
    return karaoke;
  }

  public boolean isForced() {
    return forced;
  }

  public boolean isHearingImpaired() {
    return hearing_impaired;
  }

  public boolean isVisualImpaired() {
    return visual_impaired;
  }

  public boolean isCleanEffects() {
    return clean_effects;
  }

  public boolean isAttachedPic() {
    return attached_pic;
  }

  public boolean isTimedThumbnails() {
    return timed_thumbnails;
  }

  public boolean isNonDiegetic() {
    return non_diegetic;
  }

  public boolean isCaptions() {
    return captions;
  }

  public boolean isDescriptions() {
    return descriptions;
  }

  public boolean isMetadata() {
    return metadata;
  }

  public boolean isDependent() {
    return dependent;
  }

  public boolean isStillImage() {
    return still_image;
  }
}
