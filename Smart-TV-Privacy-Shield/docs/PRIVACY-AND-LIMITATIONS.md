# Privacy, permissions, and limitations

## Camera and microphone

Android TV / Google TV controls permissions at the operating-system and manufacturer level. This app deliberately requests neither CAMERA nor RECORD_AUDIO permission and does not attempt to inspect other apps.

To review controls, open the TV's Privacy settings. Depending on the Android version and manufacturer, look for camera access, microphone access, permission manager, and app permissions. Review individual streaming and voice-assistant apps too. Some TVs have physical camera shutters or microphone mute switches; those are separate from software settings.

An ordinary third-party app cannot promise to intercept every camera or microphone request from every other app. System-level controls remain authoritative.

## Advertising and tracking

Some TVs and apps use advertising identifiers, analytics, content recommendations, and viewing-activity settings. Their names and locations vary. Review privacy, advertising, recommendations, diagnostics, and viewing-information settings in the TV menus and in individual apps.

DNS filtering can block requests to known ad and tracking domains, but it is not complete:
- First-party ads may share domains with the content being viewed.
- Some apps use encrypted DNS or hard-coded endpoints.
- Domain lists can become stale.
- Blocking can break playback, login, casting, or app functions.

Do not describe a domain as a tracker without a credible, maintained source. Keep blocklists transparent, versioned, and easy to disable.

## Private DNS

Android versions and TV manufacturers expose different network settings. If the TV offers Private DNS, users can choose a DNS filtering provider themselves after reviewing that provider's privacy policy, logging practices, and reliability. This MVP does not silently choose a provider or change DNS settings.

## Project data handling

Current MVP:
- No INTERNET permission.
- No camera, microphone, location, contacts, or storage permissions.
- No analytics, advertising SDK, account, or telemetry.
- No data collection or transmission by this app.

## Compatibility

Settings intents may be unavailable or redirected by a TV manufacturer. If a button does not open the expected page, use the TV remote: Home > Settings, then find Network or Privacy. Exact menu labels vary.
