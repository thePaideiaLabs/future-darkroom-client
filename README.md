**English** | [简体中文](README.zh-CN.md) | [繁體中文](README.zh-Hant.md) | [Français](README.fr.md) | [日本語](README.ja.md) | [Español](README.es.md) | [Русский](README.ru.md) | [العربية](README.ar.md)

# Future Darkroom — Official Desktop & Android Clients

Official desktop and Android clients for Future Darkroom — an adaptive question bank, knowledge graph, and deliberate study platform.

**Official Website**: [https://futuredarkroom.com](https://futuredarkroom.com)

## Download (`v1.0.0`)

| Platform | File | Size | Notes |
| --- | --- | --- | --- |
| Android | [`FutureDarkroom-1.0.0-Android.apk`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/FutureDarkroom-1.0.0-Android.apk) | 2.0 MB | Signed APK (Android 9+ / API 28+), sideload ready |
| Windows x64 | [`FutureDarkroom-1.0.0-Windows-x64.exe`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/FutureDarkroom-1.0.0-Windows-x64.exe) | 74.9 MB | NSIS installer (unsigned) |
| macOS (Apple Silicon) | [`FutureDarkroom-1.0.0-macOS-arm64.dmg`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/FutureDarkroom-1.0.0-macOS-arm64.dmg) | 92.6 MB | M1 / M2 / M3 / M4 (ad-hoc signed) |
| macOS (Intel) | [`FutureDarkroom-1.0.0-macOS-x64.dmg`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/FutureDarkroom-1.0.0-macOS-x64.dmg) | 99.6 MB | Intel x86_64 (ad-hoc signed) |
| Linux x64 (AppImage) | [`future-darkroom-1.0.0-Linux-x86_64.AppImage`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/future-darkroom-1.0.0-Linux-x86_64.AppImage) | 102.4 MB | Portable AppImage (chmod +x to run) |
| Linux x64 (deb) | [`future-darkroom-1.0.0-Linux-amd64.deb`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/future-darkroom-1.0.0-Linux-amd64.deb) | 71.2 MB | Debian / Ubuntu package |
| Linux ARM64 (AppImage) | [`future-darkroom-1.0.0-Linux-arm64.AppImage`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/future-darkroom-1.0.0-Linux-arm64.AppImage) | 102.7 MB | Portable AppImage (chmod +x to run) |
| Linux ARM64 (deb) | [`future-darkroom-1.0.0-Linux-arm64.deb`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/future-darkroom-1.0.0-Linux-arm64.deb) | 66.8 MB | Debian / Ubuntu package |

**iOS & iPadOS**: Apple restricts unapproved sideloading; open the website in Safari, tap **Share**, and select **Add to Home Screen** for a full-screen PWA experience.

## Installation Notes

### Android

Requires Android 9 (API 28) or later. Enable **Install unknown apps** in system settings, then open the downloaded `.apk` file.

### Windows

The installer is not EV code-signed, so Microsoft Defender SmartScreen may display an "Unknown publisher" prompt. Click **More info** → **Run anyway**.

### macOS

The app is ad-hoc signed and not notarized with Apple. On first launch, **right-click the app → Open → Open**, or allow it under **System Settings → Privacy & Security → Open Anyway**.

### Linux

AppImage runs directly without installation:

```bash
chmod +x future-darkroom-1.0.0-Linux-x86_64.AppImage
./future-darkroom-1.0.0-Linux-x86_64.AppImage
```

Debian / Ubuntu installation:

```bash
sudo dpkg -i future-darkroom-1.0.0-Linux-amd64.deb
```

## Architecture & Privacy

- Dedicated native wrapper window synced live with the web application — no manual content updates required.
- Authentication, payments, and downloads run directly inside the app.
- Minimal permissions: Android requests only network permissions.

## Build from Source

Desktop clients use Electron (`desktop/`); the Android client is a native WebView project (`android/`). Release signing keys are excluded from this repository.

## License

Client wrapper source code is provided for transparency. Brand assets and platform content remain the property of Paideia Labs and Future Darkroom.
