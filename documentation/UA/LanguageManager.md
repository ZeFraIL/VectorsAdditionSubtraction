# LanguageManager

## Опис
`LanguageManager` — статичний допоміжний клас для збереження, нормалізації та застосування вибраної мови інтерфейсу в усіх активностях. Використовує `SharedPreferences` (`app_language_prefs`) зі значенням за замовчуванням **англійська (`"en"`)** та інтегрується з `AppCompatDelegate.setApplicationLocales`.

## Константи
- `LANG_ENGLISH` (`"en"`), `LANG_RUSSIAN` (`"ru"`), `LANG_UKRAINIAN` (`"uk"`), `LANG_POLISH` (`"pl"`), `LANG_CZECH` (`"cs"`), `LANG_HEBREW` (`"he"`), а також `DEFAULT_LANGUAGE` (`"en"`).

## Методи
### `getSavedLanguage(Context context)`
- **Опис**: Повертає нормалізований код збереженої мови з `SharedPreferences` (під час першого запуску — `"en"`).

### `saveLanguage(Context context, String languageCode)`
- **Опис**: Нормалізує та зберігає код вибраної мови в `SharedPreferences`.

### `setAndApplyLanguage(Context context, String languageCode)`
- **Опис**: Зберігає вибрану мову та застосовує її через `AppCompatDelegate.setApplicationLocales`, якщо вона відрізняється від поточної локалі застосунку.

### `applySavedLanguage(Context context)`
- **Опис**: Гарантує застосування збереженої локалі (або англійської за замовчуванням) через `AppCompatDelegate`.

### `normalizeLanguageCode(String code)`
- **Опис**: Видаляє регіональний суфікс, уніфікує коди `"iw"` і `"he"` до `LANG_HEBREW` для різних версій Android та повертає `DEFAULT_LANGUAGE` для непідтримуваних значень.
