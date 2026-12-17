# Roadmap — My Brain Security Edition

Security and compatibility work precede storage and synchronization enhancements.

## 1.0 — Security Foundation
- [x] Add confirmation before external share intents write notes, tasks, or bookmarks.
- [x] Document the initial manifest and share-activity review.
- [ ] Complete Android host tests and release build.
- [ ] Perform device-level share, cancel, and save verification.
- [ ] Review all merged-manifest exported components and provider URI permissions.
- [ ] Publish a reproducible security test report.

## 1.5 — Private Storage
- Evaluate encrypted local storage and key lifecycle.
- Integrate Android Keystore and biometric authentication without treating biometrics as a recoverable encryption key.
- Define safe attachment storage, backup exclusions, and recovery behavior.
- Preserve offline access and existing user data.

## 2.0 — WebDAV and Nextcloud
- Add optional WebDAV synchronization alongside the original LAN synchronization.
- Keep transports independent behind a shared synchronization engine.
- Encrypt data on-device before upload (end-to-end encryption).
- Add incremental sync, integrity checks, device identity, conflict handling, and version history.
- Never require network access to open local data.

## 2.5 — Knowledge Library
- Add PDF, image, audio, and video attachments.
- Add an integrated PDF viewer and offline attachment management.
- Add a Web Clipper for saving web pages and relevant resources.
- Keep attachment binaries outside the relational database; store verified metadata and references in the database.

## Development principles
- Preserve upstream attribution and GPL-3.0 licensing.
- Keep upstream features and LAN sync working unless a documented security reason requires change.
- Implement features in isolated modules with tests and migration plans.
- Do not advertise security properties until implemented and independently verified.
