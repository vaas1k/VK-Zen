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
| `patches-1.5.0.mpp` | Бандл патчей Morphe для ВКонтакте | [Скачать](https://github.com/vaas1k/VK-Zen/releases/download/v1.5.0/patches-1.5.0.mpp) |

> Поддерживаемые версии ВКонтакте: **10.2**, **10.0**, **8.201**, **8.200**, **8.195**.

## 🛡️ Проверка на вирусы

<!-- AV_SCAN_START -->
_Отчёт о проверке публикуется автоматически при выпуске релиза._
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
