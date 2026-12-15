package net.bramp.ffmpeg;

import static net.bramp.ffmpeg.FFmpegUtils.*;
import static org.junit.Assert.assertEquals;

import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.junit.Test;

public class FFmpegUtilsTest {

  @Test(expected = AssertionError.class)
  public void testAbstractUtilsClass() {
    new FFmpegUtils();
  }

  @Test
  @SuppressWarnings({"deprecation", "InlineMeInliner"})
  public void testMillisecondsToString() {
    assertEquals("00:01:03.123", millisecondsToString(63123));
    assertEquals("00:01:03", millisecondsToString(63000));
    assertEquals("01:23:45.678", millisecondsToString(5025678));
    assertEquals("00:00:00", millisecondsToString(0));
    assertEquals("00:00:00.001", millisecondsToString(1));
  }

  @Test
  @SuppressWarnings({"deprecation", "InlineMeInliner"})
  public void testMillisecondsToStringNegative() {
    assertEquals("-00:00:00.001", millisecondsToString(-1));
  }

  @Test
  @SuppressWarnings({"deprecation", "InlineMeInliner"})
  public void testMillisecondsToStringNegativeLarge() {
    assertEquals("-34:17:36.789", millisecondsToString(-123456789));
  }

  @Test
  public void testToTimecode() {
    assertEquals("00:00:00", toTimecode(0, TimeUnit.NANOSECONDS));
    assertEquals("00:00:00.000000001", toTimecode(1, TimeUnit.NANOSECONDS));
    assertEquals("-00:00:00.000000001", toTimecode(-1, TimeUnit.NANOSECONDS));
    assertEquals("00:00:00.000001", toTimecode(1, TimeUnit.MICROSECONDS));
    assertEquals("00:00:00.001", toTimecode(1, TimeUnit.MILLISECONDS));
    assertEquals("00:00:01", toTimecode(1, TimeUnit.SECONDS));
    assertEquals("00:01:00", toTimecode(1, TimeUnit.MINUTES));
    assertEquals("01:00:00", toTimecode(1, TimeUnit.HOURS));
  }

  @Test
  public void testFromTimecode() {
    assertEquals(63123000000L, fromTimecode("00:01:03.123"));
    assertEquals(-63123000000L, fromTimecode("-00:01:03.123"));
    assertEquals(63000000000L, fromTimecode("00:01:03"));
    assertEquals(5025678000000L, fromTimecode("01:23:45.678"));
    assertEquals(0, fromTimecode("00:00:00"));
  }

  @Test
  public void testParseBitrate() {
    assertEquals(12300, parseBitrate("12.3kbits/s"));
    assertEquals(1000, parseBitrate("1kbits/s"));
    assertEquals(123, parseBitrate("0.123kbits/s"));
    assertEquals(-1, parseBitrate("N/A"));
  }

  @Test(expected = IllegalArgumentException.class)
  public void testParseBitrateInvalidEmpty() {
    parseBitrate("");
  }

  @Test(expected = IllegalArgumentException.class)
  public void testParseBitrateInvalidNumber() {
    parseBitrate("12.3");
  }

  @Test
  public void testDurationFormattingIgnoresDefaultLocale() {
    Locale original = Locale.getDefault(Locale.Category.FORMAT);
    try {
      Locale.setDefault(Locale.Category.FORMAT, Locale.GERMANY);
      assertEquals("1.5", millisToSeconds(1500));
      Locale.setDefault(Locale.Category.FORMAT, Locale.forLanguageTag("ar-EG-u-nu-arab"));
      assertEquals("00:00:01", toTimecode(1, TimeUnit.SECONDS));
      assertEquals("00:00:01.5", toTimecode(1500, TimeUnit.MILLISECONDS));
    } finally {
      Locale.setDefault(Locale.Category.FORMAT, original);
    }
  }

  @Test
  public void testMillisToSeconds() {
    assertEquals("0", millisToSeconds(0));
    assertEquals("5", millisToSeconds(5000));
    assertEquals("120", millisToSeconds(120000));
    assertEquals("0.001", millisToSeconds(1));
    assertEquals("0.005", millisToSeconds(5));
    assertEquals("0.01", millisToSeconds(10));
    assertEquals("0.1", millisToSeconds(100));
    assertEquals("0.5", millisToSeconds(500));
    assertEquals("1.5", millisToSeconds(1500));
    assertEquals("0.003", millisToSeconds(3));
  }
}
