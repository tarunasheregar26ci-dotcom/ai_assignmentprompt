# Privacy and capability boundaries

## Data handling
The current app is a local static web app. It contains no analytics, telemetry, advertising SDK, account login, remote endpoint, or network request. It does not read viewing history or collect TV settings.

## Permissions
The app manifest declares no required permissions. The app does not request camera, microphone, location, or storage access.

## System-control limits
A normal third-party webOS app must not assume it can change system-wide camera or microphone permissions, control other apps' permissions, or disable all advertising and tracking. This project provides guidance for settings exposed by the TV rather than claiming enforcement.

## Compatibility
LG changes menus and available privacy options across model years, regions, and firmware releases. Verify every instruction on the target TV. Compatibility contributions should identify the TV model and installed webOS version.

## Safety
Do not use undocumented service menus, privileged commands, firmware modifications, or unverified network-blocking rules based only on this guide. Incorrect changes can disrupt streaming, updates, or other TV functions.
