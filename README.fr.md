[English](README.md) | [简体中文](README.zh-CN.md) | [繁體中文](README.zh-Hant.md) | **Français** | [日本語](README.ja.md) | [Español](README.es.md) | [Русский](README.ru.md) | [العربية](README.ar.md)

# Future Darkroom — Clients officiels de bureau et Android

Clients officiels de bureau et Android pour Future Darkroom — banque de questions adaptative, graphe de connaissances et plateforme d'apprentissage ciblé.

**Site officiel**: [https://futuredarkroom.com](https://futuredarkroom.com)

## Téléchargement (`v1.0.0`)

| Plateforme | Fichier | Taille | Notes |
| --- | --- | --- | --- |
| Android | [`FutureDarkroom-1.0.0-Android.apk`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/FutureDarkroom-1.0.0-Android.apk) | 2.0 MB | APK signé (Android 9+ / API 28+) |
| Windows x64 | [`FutureDarkroom-1.0.0-Windows-x64.exe`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/FutureDarkroom-1.0.0-Windows-x64.exe) | 74.9 MB | Installateur NSIS (non signé) |
| macOS (Apple Silicon) | [`FutureDarkroom-1.0.0-macOS-arm64.dmg`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/FutureDarkroom-1.0.0-macOS-arm64.dmg) | 92.6 MB | Puces M1 / M2 / M3 / M4 (signature ad-hoc) |
| macOS (Intel) | [`FutureDarkroom-1.0.0-macOS-x64.dmg`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/FutureDarkroom-1.0.0-macOS-x64.dmg) | 99.6 MB | Processeurs Intel x86_64 (signature ad-hoc) |
| Linux x64 (AppImage) | [`future-darkroom-1.0.0-Linux-x86_64.AppImage`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/future-darkroom-1.0.0-Linux-x86_64.AppImage) | 102.4 MB | AppImage portable (chmod +x pour exécuter) |
| Linux x64 (deb) | [`future-darkroom-1.0.0-Linux-amd64.deb`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/future-darkroom-1.0.0-Linux-amd64.deb) | 71.2 MB | Paquet Debian / Ubuntu |
| Linux ARM64 (AppImage) | [`future-darkroom-1.0.0-Linux-arm64.AppImage`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/future-darkroom-1.0.0-Linux-arm64.AppImage) | 102.7 MB | AppImage portable (chmod +x pour exécuter) |
| Linux ARM64 (deb) | [`future-darkroom-1.0.0-Linux-arm64.deb`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/future-darkroom-1.0.0-Linux-arm64.deb) | 66.8 MB | Paquet Debian / Ubuntu |

**iOS & iPadOS** : ouvrez le site dans Safari, touchez **Partager**, puis choisissez **Sur l'écran d'accueil** pour profiter de l'application Web progressive en plein écran.

## Instructions d'installation

### Android

Requiert Android 9 (API 28) ou ultérieur. Autorisez l'installation d'applications provenant de sources inconnues, puis ouvrez le fichier `.apk`.

### Windows

L'installateur n'est pas signé numériquement. Si SmartScreen affiche un avertissement, cliquez sur **Informations complémentaires** → **Exécuter quand même**.

### macOS

Signé ad-hoc sans notarisation Apple. Au premier lancement, faites **clic droit sur l'application → Ouvrir → Ouvrir**, ou autorisez-la dans **Réglages Système → Confidentialité et sécurité → Ouvrir quand même**.

### Linux

Exécuter AppImage sans installation :

```bash
chmod +x future-darkroom-1.0.0-Linux-x86_64.AppImage
./future-darkroom-1.0.0-Linux-x86_64.AppImage
```

Installer le paquet Debian / Ubuntu :

```bash
sudo dpkg -i future-darkroom-1.0.0-Linux-amd64.deb
```

## Architecture et confidentialité

- Fenêtre native dédiée synchronisée en temps réel avec l'application Web.
- L'authentification, les paiements et les téléchargements fonctionnent directement dans l'application.
- Permissions minimales : Android ne demande que les autorisations réseau.

## Compiler depuis les sources

Le client de bureau repose sur Electron (`desktop/`) et le client Android sur WebView (`android/`). Les clés de signature ne sont pas incluses dans ce dépôt.

## Licence

Le code source du wrapper client est public. Les marques et contenus de la plateforme restent la propriété de Paideia Labs et de Future Darkroom.
