# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

For versions before 2.0.0, see the [GitHub releases](https://github.com/jacobras/Human-Readable/releases).

## [Unreleased]

## [2.0.1] - 2027-01-02

### Changed

- Update Kotlin to 2.5.0.

### Fixed

- Formatting of negative numbers between -1 and 0, e.g. "-0.05" instead of "0.-5"
  ([#214](https://github.com/jacobras/Human-Readable/pull/214), thanks @Claniel!).
- Abbreviation of negative numbers, e.g. "-10K" for -10,000
  ([#214](https://github.com/jacobras/Human-Readable/pull/214), thanks @Claniel!).

## [2.0.0] - 2026-10-02

The biggest update to the library yet. All changes are in the time section. Backwards compatible with v1, but with a
slight behavioural fix in the default rounding (see "Fixed").

### Added

- Date formatting styles: `Long` ("1 hour, 50 minutes"), `Short` ("1 hr, 50 min") and `Narrow` ("1h 50m").
- Time formatting styles: `Regular` ("1 hour, 50 minutes") and `Digital` ("01:50:00").
- Multi-part formatting, with cut-off rules for subparts.
- Smallest duration to format.
- Approximation word, prefixing "about" if the formatted time is not exact (i.e. a part was dropped or rounded).
- Limiting the units used in formatting.
- Today/tomorrow/yesterday formatting.
- Configurable rounding, applied to the last part only in case of multi-part formatting: `HalfUp` (default), `Floor` and
  `IfClose` (rounds up on 55 seconds/55 minutes/23 hours/6 days, configurable).
- Support for tvOS, watchOS and the native targets linuxArm64, linuxX64, macosArm64 and mingwX64.

### Changed

- Replace the Libres dependency with a custom i18n implementation.

### Fixed

- Default rounding `HalfUp` is now applied consistently.

[unreleased]: https://github.com/jacobras/Human-Readable/compare/2.0.1...HEAD
[2.0.1]: https://github.com/jacobras/Human-Readable/compare/2.0.0...2.0.1
[2.0.0]: https://github.com/jacobras/Human-Readable/releases/tag/2.0.0