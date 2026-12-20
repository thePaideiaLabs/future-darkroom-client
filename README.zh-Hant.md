[English](README.md) | [简体中文](README.zh-CN.md) | **繁體中文** | [Français](README.fr.md) | [日本語](README.ja.md) | [Español](README.es.md) | [Русский](README.ru.md) | [العربية](README.ar.md)

# 未來暗房 — 官方全平台桌面端與 Android 客戶端

未來暗房官方桌面端與 Android 客戶端——自適應題庫、知識圖譜與刻意練習學習平台。

**官方網站**: [https://futuredarkroom.com](https://futuredarkroom.com)

## 下載位址 (`v1.0.0`)

| 平台 | 安裝包檔案 | 大小 | 說明 |
| --- | --- | --- | --- |
| Android | [`FutureDarkroom-1.0.0-Android.apk`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/FutureDarkroom-1.0.0-Android.apk) | 2.0 MB | 已簽名 APK（Android 9+），可直接側載安裝 |
| Windows x64 | [`FutureDarkroom-1.0.0-Windows-x64.exe`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/FutureDarkroom-1.0.0-Windows-x64.exe) | 74.9 MB | NSIS 安裝包（未簽名） |
| macOS (Apple 晶片) | [`FutureDarkroom-1.0.0-macOS-arm64.dmg`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/FutureDarkroom-1.0.0-macOS-arm64.dmg) | 92.6 MB | Apple Silicon M 系列（ad-hoc 簽名） |
| macOS (Intel 晶片) | [`FutureDarkroom-1.0.0-macOS-x64.dmg`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/FutureDarkroom-1.0.0-macOS-x64.dmg) | 99.6 MB | Intel 晶片（ad-hoc 簽名） |
| Linux x64 (AppImage) | [`future-darkroom-1.0.0-Linux-x86_64.AppImage`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/future-darkroom-1.0.0-Linux-x86_64.AppImage) | 102.4 MB | 免安裝可攜版（賦予執行權限即可執行） |
| Linux x64 (deb) | [`future-darkroom-1.0.0-Linux-amd64.deb`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/future-darkroom-1.0.0-Linux-amd64.deb) | 71.2 MB | Debian / Ubuntu 安裝包 |
| Linux ARM64 (AppImage) | [`future-darkroom-1.0.0-Linux-arm64.AppImage`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/future-darkroom-1.0.0-Linux-arm64.AppImage) | 102.7 MB | 免安裝可攜版（賦予執行權限即可執行） |
| Linux ARM64 (deb) | [`future-darkroom-1.0.0-Linux-arm64.deb`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/future-darkroom-1.0.0-Linux-arm64.deb) | 66.8 MB | Debian / Ubuntu 安裝包 |

**iOS / iPadOS**：受限於 Apple 系統分發規範，請使用 Safari 開啟官方網站，點擊分享按鈕並選擇 **加入主畫面**，即可獲得全螢幕 PWA 體驗。

## 安裝說明

### Android

需 Android 9（API 28）或更新版本。於系統設定允許「安裝未知來源應用程式」後，開啟下載的 `.apk` 即可安裝。

### Windows

安裝包尚未進行商業程式碼簽章，首次執行若出現 SmartScreen 提示，請點擊 **更多資訊** → **仍要執行**。

### macOS

應用程式採 ad-hoc 簽章且尚未經 Apple 公證。首次開啟請 **右鍵點擊應用程式 → 開啟 → 開啟**，或於 **系統設定 → 隱私權與安全性 → 強制打開**。

### Linux

AppImage 無須安裝，賦予執行權限即可直接啟動：

```bash
chmod +x future-darkroom-1.0.0-Linux-x86_64.AppImage
./future-darkroom-1.0.0-Linux-x86_64.AppImage
```

Debian / Ubuntu 安裝 `.deb`：

```bash
sudo dpkg -i future-darkroom-1.0.0-Linux-amd64.deb
```

## 架構與隱私說明

- 原生輕量視窗外殼，即時同步線上最新網頁應用，無須手動更新內容。
- 登入驗證、付款與檔案下載皆可於應用程式內完成。
- 最小權限原則：Android 僅申請基本網路連線權限。

## 從原始碼建置

桌面端採用 Electron（`desktop/`），Android 端為原生 WebView 專案（`android/`）。簽章金鑰未包含於公開儲存庫中。

## 版權聲明

客戶端外殼原始碼公開供檢視；平台品牌資產與內容版權歸 Paideia Labs 與 未來暗房 所有。
