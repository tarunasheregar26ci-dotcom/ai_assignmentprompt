# LG TV Privacy Shield

A lightweight, remote-friendly privacy dashboard and settings guide for LG webOS TVs.

## Features
- TV-friendly interface navigable with a remote or keyboard.
- Guidance for reviewing privacy, voice, advertising, and app-permission settings.
- Clear capability boundaries: it does not pretend to control privileged TV settings.
- Local static web assets; no analytics, accounts, telemetry, external scripts, or network calls.

## What it does not do
- It does not globally disable the TV camera or microphone.
- It does not change permissions belonging to other apps.
- It does not block advertisements, trackers, DNS requests, or network traffic.
- It does not inspect viewing activity or collect personal information.

Menu names and controls vary by TV model, region, and webOS version. Treat this as a guide, not a guarantee that every menu exists on every TV.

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
