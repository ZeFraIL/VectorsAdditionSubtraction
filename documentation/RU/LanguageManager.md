# LanguageManager

## Описание
`LanguageManager` — вспомогательный утилитный класс для сохранения, нормализации и применения выбранного языка интерфейса во всех активностях. Использует `SharedPreferences` (`app_language_prefs`) со значением по умолчанию **английский (`"en"`)** и интегрируется с AndroidX Per-App Language Preferences (`AppCompatDelegate.setApplicationLocales`).

## Константы
- `LANG_ENGLISH` (`"en"`), `LANG_RUSSIAN` (`"ru"`), `LANG_UKRAINIAN` (`"uk"`), `LANG_POLISH` (`"pl"`), `LANG_CZECH` (`"cs"`), `LANG_HEBREW` (`"he"`), а также `DEFAULT_LANGUAGE` (`"en"`).

## Методы
### `getSavedLanguage(Context context)`
- **Описание**: Возвращает нормализованный код сохранённого языка из `SharedPreferences` (при первом входе — `"en"`).

### `saveLanguage(Context context, String languageCode)`
- **Описание**: Нормализует и сохраняет код выбранного языка в `SharedPreferences`.

### `setAndApplyLanguage(Context context, String languageCode)`
- **Описание**: Сохраняет выбранный язык и применяет его через `AppCompatDelegate.setApplicationLocales`, если он отличается от текущей локали приложения.

### `applySavedLanguage(Context context)`
- **Описание**: Гарантирует, что сохранённая локаль (или английский по умолчанию) применена через `AppCompatDelegate`.

### `normalizeLanguageCode(String code)`
- **Описание**: Удаляет региональный суффикс, приводит коды `"iw"` и `"he"` к единому `LANG_HEBREW` (исключая зацикливание на разных версиях Android) и возвращает `DEFAULT_LANGUAGE` для неподдерживаемых значений.
