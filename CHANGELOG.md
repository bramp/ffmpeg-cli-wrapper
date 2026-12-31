# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/).

## [Unreleased]

### Added
- Exposed packets and frames in probe order.

### Changed
- The default process runner now separates stderr from stdout. FFmpeg and FFprobe log diagnostics through SLF4J unless a custom error stream is set.
- Adopted hardened SHA-pinned GitHub Actions workflows, grouped Dependabot updates with release cooldowns, and unattended minor/patch Dependabot auto-merge.
- Standardized `Makefile` targets (`all`, `install`, `format-check`, `analyze`, `test-ci`, `fix`, `upgrade`) and updated `.pre-commit-config.yaml` to `v6.0.0`.

## [0.9.2] - 2026-04-07

### Changed
- Maintenance release published via Sonatype Central Portal with automated Javadoc Pages deployment.
