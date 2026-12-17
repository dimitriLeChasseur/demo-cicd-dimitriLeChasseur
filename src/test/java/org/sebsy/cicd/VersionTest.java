package org.sebsy.cicd;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Arrange / Act / Assert, one behaviour per test — the shape the labs extend. */
class VersionTest {

  @Test
  @DisplayName("parse reads MAJOR.MINOR.PATCH")
  void parse_reads_the_three_numbers() {
    Version version = Version.parse("1.4.2");

    assertEquals(1, version.major());
    assertEquals(4, version.minor());
    assertEquals(2, version.patch());
  }

  @Test
  @DisplayName("a feature resets the patch")
  void next_minor_resets_the_patch() {
    Version next = Version.parse("1.4.2").nextMinor();

    assertEquals("1.5.0", next.toString());
  }

  @Test
  @DisplayName("versions compare number by number, not as text")
  void compare_is_numeric() {
    assertTrue(Version.parse("2.0.0").compareTo(Version.parse("1.9.0")) > 0);
  }

  @Test
  @DisplayName("a malformed version is rejected, never guessed")
  void parse_rejects_garbage() {
    assertThrows(IllegalArgumentException.class, () -> Version.parse("1.4"));
  }

  @Test
  @DisplayName("non-numeric version parts are rejected")
  void parse_rejects_non_numeric_parts() {
    assertThrows(IllegalArgumentException.class, () -> Version.parse("a.b.c"));
  }

  @Test
  @DisplayName("negative version numbers are rejected")
  void parse_rejects_negative_numbers() {
    assertThrows(IllegalArgumentException.class, () -> Version.parse("-1.0.0"));
  }

  @Test
  @DisplayName("parse accepts 0.0.0")
  void parse_zero_version() {
    Version version = Version.parse("0.0.0");

    assertEquals("0.0.0", version.toString());
  }

  @Test
  @DisplayName("2.0.0 is greater than 1.99.99")
  void compare_major_over_minor_and_patch() {
    assertTrue(Version.parse("2.0.0").compareTo(Version.parse("1.99.99")) > 0);
  }

  @Test
  @DisplayName("a major release bumps major and resets minor and patch")
  void next_major_resets_minor_and_patch() {
    Version next = Version.parse("1.4.2").nextMajor();

    assertEquals("2.0.0", next.toString());
  }

  @Test
  @DisplayName("a fix bumps only the patch")
  void next_patch_bumps_only_the_patch() {
    Version next = Version.parse("1.4.2").nextPatch();

    assertEquals("1.4.3", next.toString());
  }
}
