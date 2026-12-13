package net.bramp.ffmpeg.probe;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import net.bramp.ffmpeg.adapter.BooleanTypeAdapter;

/** Represents the AV_DISPOSITION_* fields. */
public class FFmpegDisposition {
  /**
   * @deprecated Use {@link #isDefault()} instead.
   */
  @Deprecated
  @SerializedName("default")
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean _default;

  /**
   * @deprecated Use {@link #isDub()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean dub;

  /**
   * @deprecated Use {@link #isOriginal()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean original;

  /**
   * @deprecated Use {@link #isComment()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean comment;

  /**
   * @deprecated Use {@link #isLyrics()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean lyrics;

  /**
   * @deprecated Use {@link #isKaraoke()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean karaoke;

  /**
   * @deprecated Use {@link #isForced()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean forced;

  /**
   * @deprecated Use {@link #isHearingImpaired()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean hearing_impaired;

  /**
   * @deprecated Use {@link #isVisualImpaired()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean visual_impaired;

  /**
   * @deprecated Use {@link #isCleanEffects()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean clean_effects;

  /**
   * @deprecated Use {@link #isAttachedPic()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean attached_pic;

  /**
   * @deprecated Use {@link #isTimedThumbnails()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean timed_thumbnails;

  /**
   * @deprecated Use {@link #isNonDiegetic()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean non_diegetic;

  /**
   * @deprecated Use {@link #isCaptions()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean captions;

  /**
   * @deprecated Use {@link #isDescriptions()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean descriptions;

  /**
   * @deprecated Use {@link #isMetadata()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean metadata;

  /**
   * @deprecated Use {@link #isDependent()} instead.
   */
  @Deprecated
  @JsonAdapter(BooleanTypeAdapter.class)
  public boolean dependent;

  /**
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
