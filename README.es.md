[English](README.md) | [简体中文](README.zh-CN.md) | [繁體中文](README.zh-Hant.md) | [Français](README.fr.md) | [日本語](README.ja.md) | **Español** | [Русский](README.ru.md) | [العربية](README.ar.md)

# Future Darkroom — Clientes oficiales de escritorio y Android

Clientes oficiales de escritorio y Android para Future Darkroom: banco de preguntas adaptativo, grafo de conocimiento y plataforma de estudio deliberado.

**Sitio web oficial**: [https://futuredarkroom.com](https://futuredarkroom.com)

## Descargas (`v1.0.0`)

| Plataforma | Archivo | Tamaño | Notas |
| --- | --- | --- | --- |
| Android | [`FutureDarkroom-1.0.0-Android.apk`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/FutureDarkroom-1.0.0-Android.apk) | 2.0 MB | APK firmado (Android 9+ / API 28+) |
| Windows x64 | [`FutureDarkroom-1.0.0-Windows-x64.exe`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/FutureDarkroom-1.0.0-Windows-x64.exe) | 74.9 MB | Instalador NSIS (sin firma) |
| macOS (Apple Silicon) | [`FutureDarkroom-1.0.0-macOS-arm64.dmg`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/FutureDarkroom-1.0.0-macOS-arm64.dmg) | 92.6 MB | Chips M1 / M2 / M3 / M4 (firma ad-hoc) |
| macOS (Intel) | [`FutureDarkroom-1.0.0-macOS-x64.dmg`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/FutureDarkroom-1.0.0-macOS-x64.dmg) | 99.6 MB | Intel x86_64 (firma ad-hoc) |
| Linux x64 (AppImage) | [`future-darkroom-1.0.0-Linux-x86_64.AppImage`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/future-darkroom-1.0.0-Linux-x86_64.AppImage) | 102.4 MB | AppImage portátil (chmod +x para ejecutar) |
| Linux x64 (deb) | [`future-darkroom-1.0.0-Linux-amd64.deb`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/future-darkroom-1.0.0-Linux-amd64.deb) | 71.2 MB | Paquete Debian / Ubuntu |
| Linux ARM64 (AppImage) | [`future-darkroom-1.0.0-Linux-arm64.AppImage`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/future-darkroom-1.0.0-Linux-arm64.AppImage) | 102.7 MB | AppImage portátil (chmod +x para ejecutar) |
| Linux ARM64 (deb) | [`future-darkroom-1.0.0-Linux-arm64.deb`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/future-darkroom-1.0.0-Linux-arm64.deb) | 66.8 MB | Paquete Debian / Ubuntu |

**iOS y iPadOS**: abre el sitio en Safari, toca **Compartir** y selecciona **Añadir a la pantalla de inicio** para usar la PWA a pantalla completa.

## Instrucciones de instalación

### Android

Requiere Android 9 (API 28) o superior. Habilita **Instalar aplicaciones desconocidas** y abre el archivo `.apk`.

### Windows

El instalador no tiene firma de código, por lo que SmartScreen puede mostrar un aviso. Haz clic en **Más información** → **Ejecutar de todas formas**.

### macOS

Firmado ad-hoc sin notarización de Apple. En el primer inicio, haz **clic derecho en la app → Abrir → Abrir** o permítela en **Ajustes del Sistema → Privacidad y seguridad → Abrir de todos modos**.

### Linux

Ejecutar AppImage sin instalación:

```bash
chmod +x future-darkroom-1.0.0-Linux-x86_64.AppImage
./future-darkroom-1.0.0-Linux-x86_64.AppImage
```

Instalar paquete Debian / Ubuntu:

```bash
sudo dpkg -i future-darkroom-1.0.0-Linux-amd64.deb
```

## Arquitectura y privacidad

- Ventana nativa dedicada sincronizada en tiempo real con la aplicación web.
- Inicio de sesión, pagos y descargas integrados dentro de la aplicación.
- Permisos mínimos: Android solo solicita acceso a la red.

## Compilar desde el código fuente

Los clientes de escritorio usan Electron (`desktop/`) y Android usa WebView nativo (`android/`). Las claves de firma no se incluyen en el repositorio.

## Licencia

El código envoltorio del cliente se publica para mayor transparencia. Los activos de marca y contenidos pertenecen a Paideia Labs y Future Darkroom.
