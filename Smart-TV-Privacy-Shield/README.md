# Smart TV Privacy Shield (Android TV / Google TV)

A remote-friendly, privacy-first Android TV utility. The first MVP helps people find the system privacy and network settings needed to review permissions and configure a filtering DNS provider.

## What this MVP does

- Opens Android's system Privacy settings (where supported).
- Opens Wi-Fi/network settings so the owner can review connectivity and DNS options.
- Opens this app's own Android app-info page.
- Explains the limits of app-level controls and gives users a privacy checklist.
- Makes no network requests, collects no analytics, and requests no camera, microphone, location, or storage permissions.

## What it does NOT do yet

- It does not silently inspect other apps or read camera/microphone activity.
- It does not change system-wide camera or microphone permissions.
- It does not currently block ads or trackers. DNS filtering is a planned, separately testable feature.
- It cannot guarantee that every TV manufacturer exposes the same settings screens.

## Build

Open this folder in Android Studio as an Android project. Use JDK 17 and Android SDK 35 or a compatible installed SDK. Let Android Studio sync Gradle, then run the app on an Android TV / Google TV emulator or device.

## Privacy promise

The app has no INTERNET permission and no analytics SDK. It only launches system settings screens after a user presses a button. See [Privacy and limitations](docs/PRIVACY-AND-LIMITATIONS.md).

## Roadmap

1. TV-friendly settings launcher (current MVP).
2. Guided setup for user-selected Private DNS filtering providers.
3. Optional DNS filtering module, only after packet forwarding, fail-open behavior, and compatibility are independently tested.
4. Manufacturer-specific guides for Android TV / Google TV devices.

## Safety

Do not install unofficial firmware or disable security protections to use this project. DNS filtering can affect streaming, sign-in, casting, and app features. Users should be able to turn it off easily.
