> [!IMPORTANT]
> Этот репозиторий **переехал и заархивирован**. Все патчи (YouTube add-on, VK Видео, VK Видео Android TV и VK Zen) теперь собираются в едином монорепозитории **[vaas1k/morphe-patches](https://github.com/vaas1k/morphe-patches)**.
>
> Новый URL источника для Morphe Manager:
> ```text
> https://raw.githubusercontent.com/vaas1k/morphe-patches/main/patches-bundle.json
> ```

<div align="center">

<img src="assets/banner.svg" alt="VK Zen" width="100%">

<p>
  <img src="https://img.shields.io/github/v/release/vaas1k/VK-Zen?style=flat-square" alt="release">
  <img src="https://img.shields.io/github/license/vaas1k/VK-Zen?style=flat-square" alt="license">
  <img src="https://img.shields.io/github/languages/top/vaas1k/VK-Zen?style=flat-square" alt="language">
  <img src="https://img.shields.io/github/stars/vaas1k/VK-Zen?style=flat-square" alt="stars">
</p>

<p>
  <a href="https://github.com/vaas1k/VK-Zen/releases/latest"><b>⬇️ Скачать</b></a> ·
  <a href="https://github.com/vaas1k/VK-Zen/releases">📦 Все релизы</a>
</p>

</div>

## ⬇️ Скачать

| Файл | Описание | Ссылка |
|---|---|---|
| `patches-1.6.0.mpp` | Бандл патчей Morphe для ВКонтакте | [Скачать](https://github.com/vaas1k/VK-Zen/releases/download/v1.6.0/patches-1.6.0.mpp) |

> Поддерживаемые версии ВКонтакте: **10.3**, **10.2**, **10.0**, **8.201**, **8.200**, **8.195**.

## 🛡️ Проверка на вирусы

<!-- AV_SCAN_START -->
[![Jotti AV: 0/14 угроз](https://img.shields.io/badge/Jotti%20AV-0%2F14%20%D1%83%D0%B3%D1%80%D0%BE%D0%B7-brightgreen?style=flat-square)](https://virusscan.jotti.org/ru-RU/filescanjob/1x5rkiodgm)

| Файл | Релиз | Результат | Дата проверки | SHA-256 | Отчёт |
|---|---|---|---|---|---|
| `patches-1.6.0.mpp` | `v1.6.0` | Чисто (`0/14` угроз) | 25 декабря 2026 г. в 21:46:57 GMT+1 | `9df00d05172248e5b4c995cef0e7f262d1f843c6be8d3df1cd2cfa56e0efe43d` | [Открыть отчёт на Jotti ↗](https://virusscan.jotti.org/ru-RU/filescanjob/1x5rkiodgm) |

<details>
<summary>Подробные результаты (14 антивирусов)</summary>

| Антивирус | Базы | Вердикт |
|---|---|---|
| Avast | 25 дек. 2026 г. | Чисто |
| BitDefender | 25 дек. 2026 г. | Чисто |
| ClamAV | 24 дек. 2026 г. | Чисто |
| Cyren | 25 дек. 2026 г. | Чисто |
| Dr. Web | 25 дек. 2026 г. | Чисто |
| eScan | 25 дек. 2026 г. | Чисто |
| Fortinet | 25 дек. 2026 г. | Чисто |
| G DATA | 25 дек. 2026 г. | Чисто |
| Ikarus | 25 дек. 2026 г. | Чисто |
| K7 AV | 25 дек. 2026 г. | Чисто |
| Kaspersky | 25 дек. 2026 г. | Чисто |
| Trend Micro | 24 дек. 2026 г. | Чисто |
| VBA32 | 25 дек. 2026 г. | Чисто |
| ZXCore | 25 дек. 2026 г. | Чисто |

</details>
<!-- AV_SCAN_END -->

---

## Описание

Патчи Morphe для Android-клиента ВКонтакте (`com.vkontakte.android`) — блокировка рекламы, авторазворачивание текстов, фоновое воспроизведение музыки и видео, кэш музыки, выбор качества видео и кастомизация интерфейса.

### Возможности

- **VK Видео и плеер:** Выбор качества по умолчанию (Авто, 1080p, 720p, 480p, 360p), блокировка рекламы в плеере и баннера под плеером, безлимитное фоновое видео (снятие 30-минутного лимита), скрытие промо установки отдельного приложения.
- **Блокировка рекламы:** Удаление рекламных и спонсорских записей из ленты, отключение рекламы в клипах, музыке и мессенджере (`Hide messenger ads` — баннер MAX и promo-link).
- **Expand Read More:** Автоматическое разворачивание сокращённых заголовков, описаний, комментариев и текстов клипов.
- **VK Музыка:** Фоновое воспроизведение и сохранение треков в офлайн-кэш без подписки, скрытие баннеров подписки.
- **Кастомизация интерфейса:** Настройка нижней панели (Tabbar), раздел настроек «VK Zen» внутри приложения, перекраска иконки VK Zen.
- **Приватность, push и защита:** Структурный обход нативных проверок подписи в `libvkcore.so` и `libvkmedia.so` (через ELF64 PLT-стаб `_exit`), отключение MyTracker, обход VPN-детекта, фикс OK Tracer для клона, исправление FCM push-уведомлений и режим параллельного клона (`com.vkontakte.android.morphe`).

### Установка

Добавьте репозиторий в Morphe Manager как удалённый источник:

```
https://github.com/vaas1k/VK-Zen
```

### Сборка

```bash
./gradlew :patches:buildAndroid --no-daemon
```

Готовый бандл появляется в `patches/build/libs/patches-*.mpp`.

### Лицензия

GPL-3.0 — см. [LICENSE](LICENSE).
