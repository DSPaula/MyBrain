# Changelog

## Unreleased — Security Edition 1.0.0

### Security
- Require visible user confirmation before external share content can create a note, task, or bookmark.
- Replace invisible share-activity presentation with the normal application theme.
- Reject unsupported actions, MIME types, empty content, and invalid bookmark URLs.
- Add bounded previews and obscured-touch filtering to confirmation dialogs.
- Add a scoped security audit and release verification checklist.

### Compatibility
- Preserve Android Sharesheet targets and the local data model.
- No database schema migration is introduced.
- LAN synchronization is not intentionally changed.
