[English](README.md) | [简体中文](README.zh-CN.md) | [繁體中文](README.zh-Hant.md) | [Français](README.fr.md) | [日本語](README.ja.md) | [Español](README.es.md) | **Русский** | [العربية](README.ar.md)

# Future Darkroom — Официальные клиенты для ПК и Android

Официальные клиенты Future Darkroom для ПК и Android — адаптивный банк заданий, граф знаний и платформа для осознанной подготовки.

**Официальный сайт**: [https://futuredarkroom.com](https://futuredarkroom.com)

## Скачать (`v1.0.0`)

| Платформа | Файл | Размер | Примечания |
| --- | --- | --- | --- |
| Android | [`FutureDarkroom-1.0.0-Android.apk`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/FutureDarkroom-1.0.0-Android.apk) | 2.0 MB | Подписанный APK (Android 9+ / API 28+) |
| Windows x64 | [`FutureDarkroom-1.0.0-Windows-x64.exe`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/FutureDarkroom-1.0.0-Windows-x64.exe) | 74.9 MB | Установщик NSIS (без подписи) |
| macOS (Apple Silicon) | [`FutureDarkroom-1.0.0-macOS-arm64.dmg`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/FutureDarkroom-1.0.0-macOS-arm64.dmg) | 92.6 MB | Apple Silicon M1–M4 (ad-hoc подпись) |
| macOS (Intel) | [`FutureDarkroom-1.0.0-macOS-x64.dmg`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/FutureDarkroom-1.0.0-macOS-x64.dmg) | 99.6 MB | Intel x86_64 (ad-hoc подпись) |
| Linux x64 (AppImage) | [`future-darkroom-1.0.0-Linux-x86_64.AppImage`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/future-darkroom-1.0.0-Linux-x86_64.AppImage) | 102.4 MB | Портативный AppImage (chmod +x для запуска) |
| Linux x64 (deb) | [`future-darkroom-1.0.0-Linux-amd64.deb`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/future-darkroom-1.0.0-Linux-amd64.deb) | 71.2 MB | Пакет Debian / Ubuntu |
| Linux ARM64 (AppImage) | [`future-darkroom-1.0.0-Linux-arm64.AppImage`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/future-darkroom-1.0.0-Linux-arm64.AppImage) | 102.7 MB | Портативный AppImage (chmod +x для запуска) |
| Linux ARM64 (deb) | [`future-darkroom-1.0.0-Linux-arm64.deb`](https://github.com/thePaideiaLabs/future-darkroom-client/releases/download/v1.0.0/future-darkroom-1.0.0-Linux-arm64.deb) | 66.8 MB | Пакет Debian / Ubuntu |

**iOS и iPadOS**: откройте сайт в Safari, нажмите **Поделиться** и выберите **На экран «Домой»** для полноэкранного режима PWA.

## Инструкция по установке

### Android

Требуется Android 9 (API 28) или новее. Разрешите установку из неизвестных источников и откройте загруженный `.apk`.

### Windows

Установщик не подписан сертификатом, поэтому SmartScreen может показать предупреждение. Нажмите **Подробнее** → **Выполнить в любом случае**.

### macOS

Приложение имеет ad-hoc подпись без нотаризации Apple. При первом запуске **нажмите правой кнопкой мыши → Открыть → Открыть** или разрешите запуск в **Системные настройки → Конфиденциальность и безопасность → Подтвердить вход**.

### Linux

Запуск AppImage без установки:

```bash
chmod +x future-darkroom-1.0.0-Linux-x86_64.AppImage
./future-darkroom-1.0.0-Linux-x86_64.AppImage
```

Установка Debian / Ubuntu:

```bash
sudo dpkg -i future-darkroom-1.0.0-Linux-amd64.deb
```

## Архитектура и конфиденциальность

- Отдельное нативное окно, работающее напрямую с актуальной веб-платформой.
- Авторизация, оплата и загрузка файлов выполняются прямо внутри приложения.
- Минимальные разрешения: на Android запрашивается только доступ к сети.

## Сборка из исходников

Клиенты для ПК основаны на Electron (`desktop/`), клиент Android — на нативном WebView (`android/`). Ключи подписи исключены из репозитория.

## Лицензия

Исходный код клиентской оболочки открыт для проверки. Брендовые материалы и учебный контент принадлежат Paideia Labs и Future Darkroom.
