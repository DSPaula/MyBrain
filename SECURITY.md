# Security Policy — My Brain Security Edition

## Scope
This fork preserves the upstream My Brain application and its local-first data model. Security changes are maintained independently from upstream.

## Reporting
Do not publish exploit details or personal data in a public issue. Use GitHub private vulnerability reporting when enabled for this repository. Otherwise contact the maintainer through the email address on the GitHub profile.

## Security principles
- Imported content must not be written to private app data without explicit, visible user confirmation.
- Exported Android components must be intentional and narrowly scoped.
- Content providers must not expose private data to untrusted callers.
- Local data remains available offline.
- Security changes must preserve user data and avoid silent database resets.

## Share-import protection
The note, task, and bookmark share targets remain exported because receiving Android Sharesheet content is an intentional feature. They now show a confirmation dialog and write only after the user selects Save. Canceling or dismissing the dialog performs no write.

This is a mitigation for silent cross-app insertion. It is not a claim that every component or every reported vulnerability has been independently resolved.

## Release gate
The branch must pass Android host tests, a release APK build, and manual device verification. See SECURITY_AUDIT.md.
