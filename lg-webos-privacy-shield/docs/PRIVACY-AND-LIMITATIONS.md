# Privacy and capability boundaries

## Data handling
The current app is a local static web app. It contains no analytics, telemetry, advertising SDK, account login, remote endpoint, or network request. It does not read viewing history or collect TV settings.

## Permissions
The app manifest declares no required permissions. The app does not request camera, microphone, location, or storage access.

## How users can restrict camera and microphone access
LG TV user guides document per-app Camera and Microphone controls in the built-in App Permissions settings on supported models. A typical path is Settings → All Settings → Support → Privacy & Terms → App Permissions. Some models place related controls under General or External Devices. Users should review both Camera and Microphone lists and deny access for apps that do not need them.

The exact menu, available permissions, and behavior vary by TV model, region, and webOS version. Follow the manual for the specific TV.

## System-control limits
This project is not a privileged system service. It cannot programmatically revoke other apps' permissions, enforce a global camera/microphone block, or guarantee a physical hardware mute. It provides instructions for settings exposed by the TV rather than claiming enforcement. Built-in voice features may be governed separately from third-party app permissions.

## Compatibility
LG changes menus and available privacy options across model years, regions, and firmware releases. Verify every instruction on the target TV. Compatibility contributions should identify the TV model and installed webOS version.

## Safety
Do not use undocumented service menus, privileged commands, firmware modifications, or unverified network-blocking rules based only on this guide. Incorrect changes can disrupt streaming, updates, or other TV functions.
