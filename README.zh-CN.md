[English](README.md) | **简体中文** | [繁體中文](README.zh-Hant.md) | [Français](README.fr.md) | [日本語](README.ja.md) | [Español](README.es.md) | [Русский](README.ru.md) | [العربية](README.ar.md)

# 未来暗房 — 官方全平台桌面端与 Android 客户端

未来暗房官方桌面端与 Android 客户端——自适应题库、知识图谱与刻意练习学习平台。

**官方网站**: [https://futuredarkroom.com](https://futuredarkroom.com)

## 下载地址 (`v1.0.0`)

| 平台 | 安装包文件 | 大小 | 说明 |
| --- | --- | --- | --- |
| Android | [`FutureDarkroom-1.0.0-Android.apk`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/FutureDarkroom-1.0.0-Android.apk) | 2.0 MB | 已签名 APK（Android 9+），可直接侧载安装 |
| Windows x64 | [`FutureDarkroom-1.0.0-Windows-x64.exe`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/FutureDarkroom-1.0.0-Windows-x64.exe) | 74.9 MB | NSIS 安装包（未签名） |
| macOS (Apple 芯片) | [`FutureDarkroom-1.0.0-macOS-arm64.dmg`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/FutureDarkroom-1.0.0-macOS-arm64.dmg) | 92.6 MB | Apple Silicon M 系列（ad-hoc 签名） |
| macOS (Intel 芯片) | [`FutureDarkroom-1.0.0-macOS-x64.dmg`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/FutureDarkroom-1.0.0-macOS-x64.dmg) | 99.6 MB | Intel 芯片（ad-hoc 签名） |
| Linux x64 (AppImage) | [`future-darkroom-1.0.0-Linux-x86_64.AppImage`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/future-darkroom-1.0.0-Linux-x86_64.AppImage) | 102.4 MB | 免安装便携版（赋予执行权限即可运行） |
| Linux x64 (deb) | [`future-darkroom-1.0.0-Linux-amd64.deb`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/future-darkroom-1.0.0-Linux-amd64.deb) | 71.2 MB | Debian / Ubuntu 安装包 |
| Linux ARM64 (AppImage) | [`future-darkroom-1.0.0-Linux-arm64.AppImage`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/future-darkroom-1.0.0-Linux-arm64.AppImage) | 102.7 MB | 免安装便携版（赋予执行权限即可运行） |
| Linux ARM64 (deb) | [`future-darkroom-1.0.0-Linux-arm64.deb`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/future-darkroom-1.0.0-Linux-arm64.deb) | 66.8 MB | Debian / Ubuntu 安装包 |

**iOS / iPadOS**：受苹果系统分发限制，请使用 Safari 打开官方网站，点击底部分享按钮并选择 **添加到主屏幕**，即可获得全屏类原生 PWA 体验。

## 安装说明

### Android

需要 Android 9（API 28）及以上版本。在系统设置中允许「安装未知来源应用」后，直接打开下载的 `.apk` 安装即可。

### Windows

安装包暂未做商业代码签名，首次运行可能会触发 SmartScreen 提示，点击 **更多信息** → **仍要运行** 即可。

### macOS

应用使用 ad-hoc 签名且未经过 Apple 公证。首次打开请 **右键点击应用 → 打开 → 打开**，或前往 **系统设置 → 隐私与安全性 → 仍要打开**。

### Linux

AppImage 无需安装，赋予可执行权限后直接运行：

```bash
chmod +x future-darkroom-1.0.0-Linux-x86_64.AppImage
./future-darkroom-1.0.0-Linux-x86_64.AppImage
```

Debian / Ubuntu 系统安装 `.deb`：

```bash
sudo dpkg -i future-darkroom-1.0.0-Linux-amd64.deb
```

## 架构与隐私说明

- 原生轻量窗口外壳，实时同步线上最新网页应用，无需频繁手动更新内容。
- 账号登录、支付与文件下载均在应用内顺畅完成。
- 最小权限原则：Android 仅申请基础网络状态权限。

## 从源码构建

桌面端基于 Electron（`desktop/`），Android 端为原生 WebView 工程（`android/`）。出于安全考虑，签名密钥不包含在本仓库中。

## 版权声明

客户端外壳源码公开透明；平台品牌资产与课程内容版权归 Paideia Labs 与 未来暗房 所有。
