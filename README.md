# 🛡️ Aether — Modern Android X-UI & VLESS Client

[![Download APK](https://img.shields.io/badge/Download-APK_v0.9.7-2EA043?style=for-the-badge&logo=android&logoColor=white)](https://github.com/Ulqiorra24/Aether-Android/releases/latest)
[![Release](https://img.shields.io/github/v/release/Ulqiorra24/Aether-Android?style=for-the-badge&label=Latest%20Release&color=0969DA)](https://github.com/Ulqiorra24/Aether-Android/releases/latest)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.0+-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Jetpack Compose](https://img.shields.io/badge/Compose-Material_3-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)](https://developer.android.com/jetpack/compose)

> 📦 **[Скачать Aether APK (v0.9.7)](https://github.com/Ulqiorra24/Aether-Android/releases/latest)** — официальный готовый файл релиза для Android.

---

## 📌 Обзор проекта

**Aether** — современный, быстрый и безопасный Android-клиент для работы с подписками **x-ui / 3x-ui**. Приложение построено на современной декларативной платформе **Jetpack Compose (Material 3)** и использует официальное высокопроизводительное ядро **Xray-core** ([AndroidLibXrayLite v26.11.9](https://github.com/2dust/AndroidLibXrayLite)) со встроенным TUN-интерфейсом.

Приложение спроектировано с акцентом на высокую скорость подключения, обход средств ТСПУ/блокировок, интеллектуальную маршрутизацию и полную незаметность для банковских приложений и сервисов.

---

## Что нового в v0.9.7

- Обновление настроек оплаты.

## Что нового в v0.9.6

- Вход с шестизначным кодом, отправленным на подтверждённый email.
- Раздел «Темы» с палитрами «Северное сияние» и «Чернильный фиолетовый».
- Автоматическая проверка VPN при одном сервере и переподключение к нему при сбое.

## 🔥 Что нового в v0.9.5

- 🔄 **Робастная обработка подписок и динамические серверы**:
  - Улучшен парсинг подписок с корректной обработкой Base64 кодировок (автоматическая очистка переносов строк и пробелов).
  - Поддержка произвольного количества серверов (любое число узлов: добавление, удаление или изменение серверов на бэкенде мгновенно отображается в приложении при обновлении).
  - Новая кнопка обновления подписки прямо на вкладке «Серверы».
- 🚀 **Разделы «Новости» и «Поддержка»**:
  - **«Новости»** — оперативные объявления и важные обновления сервиса.
  - **«Поддержка»** — прямой чат с администрацией и push-уведомления в системную шторку Android.

---

## 🛠️ Архитектура и структура компонентов

### 🎨 UI Слой (Jetpack Compose & Material 3)
* `MainScreen.kt` — Главный экран управления Сетевой защитой, мониторинг скорости (Download/Upload), список серверов (Умный режим и Все протоколы Pro), кнопка обновления подписки.
* `AuthScreen.kt` — Экран входа, двухшаговой регистрации и привязки подписок.
* `SplashScreen.kt` — Стартовый экран анимации запуска.
* `MainViewModel.kt` — Центральная ViewModel, управляющая состоянием сервиса, авторизацией и загрузкой подписок.

### ⚡ Сетевая защита и Xray Ядро
* `V2RayService.kt` — Нативный Android `Service` с TUN-интерфейсом (`10.0.0.2`), логами и мониторингом связи.
* `V2RayConfigParser.kt` — Парсер и генератор конфигураций JSON для Xray-core (VLESS + REALITY, gRPC, XHTTP, QUIC, обход РФ и LAN, DNS, Kill Switch).
* `AetherTileService.kt` — Плитка быстрой настройки (Quick Settings Tile).
