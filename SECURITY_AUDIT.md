# Security Audit — Initial Security Edition

**Scope:** Android manifest and the three inbound share activities implicated by the My Brain share-insertion advisory.
**Reviewed upstream version:** My Brain 4.0.0, versionCode 22.

## Finding
The following activities were exported and accepted ACTION_SEND / text/plain intents. Each wrote caller-supplied content into the app database without asking the user:

- SaveBookmarkActivity
- AddTaskFromShareActivity
- AddNoteFromShareActivity

A third-party app could explicitly launch these activities and cause content to be inserted silently. This is an unauthorized data-insertion issue; it does not by itself demonstrate access to existing private notes.

## Mitigation in this branch
- Keep the three share targets exported so Android Sharesheet integration remains functional.
- Use the normal app theme instead of Theme.NoDisplay.
- Require an explicit confirmation before any database write.
- Show a bounded preview of the incoming content.
- Reject invalid actions, MIME types, empty input, and invalid bookmark URLs.
- Cancel or dismiss without writing.
- Enable obscured-touch filtering on the confirmation dialog window.

## Other manifest observations
- The app FileProvider is declared with exported=false and grantUriPermissions=true.
- AndroidX Startup InitializationProvider is removed using a tools node.
- MainActivity, widget configuration activities, the calendar widget receiver, boot receiver, and quick-settings tile are exported for Android integration. They require separate component-specific review; this initial change does not alter their contracts.

## CVE distinction
The public CVE-2026-107023 record describes an insecure ContentProvider permission assignment. The My Brain share advisory describes silent writes through exported share activities. These are not identical descriptions. This branch addresses the share-activity behavior confirmed in source; it does not claim to have fixed a ContentProvider vulnerability without provider-level reproduction and verification.

## Required verification before release
- Run ./gradlew testAndroidHostTest.
- Run ./gradlew :androidApp:assembleRelease --no-daemon.
- Share a text note from another app; verify nothing is created before confirmation.
- Repeat for a task and a valid bookmark URL.
- Cancel and dismiss each dialog; verify no item is created.
- Select Save; verify exactly one item is created.
- Verify all three targets remain available in the Android Sharesheet.
- Inspect the final merged manifest for unexpected exported components and provider URI permissions.

This is a scoped source review, not a certification or complete penetration test.
