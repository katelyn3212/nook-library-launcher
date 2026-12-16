# NOOK Library Launcher

An Android shortcut application that launches the native NOOK library from third-party Android launchers.

## Motivation

After enabling USB debugging and sideloading an Android launcher on my NOOK GlowLight 4 Plus, I was able to install third-party reading applications such as Libby and Hoopla. However, the original NOOK library was not listed as an available application in my new launcher.

This application solves that problem by exposing the native NOOK interface as a standard launchable Android application.

## Features

- Opens the original NOOK interface.
- Appears in third-party Android launchers.
- Preserves access to existing NOOK books and sideloaded EPUBs.
- Requires no root access.
- Requires no additional Android permissions.
- No advertisements, tracking, or network access.

## Compatibility

Developed for:

- NOOK GlowLight 4 Plus (BNRV1300)
- Android 8.1.0 (API 27)
- Platform version 8.1.7.109(E)
- E-Ink Launcher

## Installation

1. Enable USB debugging on your NOOK.
2. Download the APK from the Releases section of this repository.
3. Connect your NOOK to your computer via USB.
4. Install the APK using Android Debug Bridge (ADB):

```bash
adb install nook-library.apk
```

5. Add NOOK Library to your third-party Android launcher's home screen.

## How It Works

The application launches the existing NOOK activity using an explicit Android intent:

```text
com.nook.partner/com.nook.partner.FacadeLauncherActivity
```

It then closes itself without modifying the original NOOK application or its library.

## Disclaimer

This is an unofficial, independent project and is not affiliated with Barnes & Noble or NOOK.

## Screenshot

<img src="screenshots/launcher.png" width="350" alt="NOOK Library in E-Ink Launcher">