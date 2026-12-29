# LG TV Privacy Shield

A lightweight, remote-friendly privacy dashboard and settings guide for LG webOS TVs.

## Camera and microphone: what actually blocks access
This app itself **does not block** camera or microphone access. A normal third-party webOS app cannot assume it has authority to revoke permissions granted to other apps or enforce a system-wide hardware block.

For supported LG TV models, use the TV's built-in per-app controls:
1. Press **Settings** on the remote.
2. Open **All Settings → Support → Privacy & Terms → App Permissions**. On some models the menu is under **General** or **External Devices**.
3. Open **Microphone** and deny access to each app that should not use it.
4. Open **Camera** and deny access to each app that should not use it.
5. Review the lists after installing apps or updating TV software.

LG's menu labels and available controls vary by model, region, and webOS version. Check the user guide for your exact TV. These controls are per-app; do not assume they disable every built-in voice feature or physically disconnect a camera/microphone.

## Features
- TV-friendly interface navigable with a remote or keyboard.
- Step-by-step guidance for camera and microphone permission review.
- Guidance for privacy, voice, advertising, and app-permission settings.
- Local static web assets; no analytics, accounts, telemetry, external scripts, or network calls.

## What it does not do
- It does not globally disable the TV camera or microphone.
- It does not change permissions belonging to other apps.
- It does not block advertisements, trackers, DNS requests, or network traffic.
- It does not inspect viewing activity or collect personal information.

## Project files
- `appinfo.json` — webOS application metadata.
- `index.html` — dashboard structure.
- `styles.css` — TV-friendly layout and focus states.
- `app.js` — local dashboard interactions.

## Preview
Open `index.html` in a modern browser.

## Package for webOS
Install LG's official webOS TV SDK/CLI on a development computer. Review the current LG app manifest requirements (including app icon assets for the target SDK), then package this directory with:

```bash
ares-package .
```

Install and test the generated IPK using LG's Developer Mode workflow and official CLI tools. Packaging and physical-TV testing have not yet been performed for this repository.

## Test status
- Source files committed: yes.
- Browser preview independently tested: no.
- webOS IPK built: no.
- Physical LG TV tested: no.

Do not describe this project as device-tested until it has been installed and verified on actual hardware.

## Contributing
Issues and pull requests with reproducible TV model, region, and webOS-version details are welcome. Never include passwords, account credentials, or personal viewing data in bug reports.

## License
No open-source license has been selected. Until a license is added, default copyright rules apply; do not assume reuse is permitted.
