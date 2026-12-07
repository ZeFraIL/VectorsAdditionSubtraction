# LanguageManager

## Description
`LanguageManager` is a static utility class responsible for storing, normalizing, and applying the user's selected interface language across all activities. It uses `SharedPreferences` (`app_language_prefs`) with **English (`"en"`)** as the default and integrates with AndroidX per-app language preferences (`AppCompatDelegate.setApplicationLocales`).

## Constants
- `LANG_ENGLISH` (`"en"`), `LANG_RUSSIAN` (`"ru"`), `LANG_UKRAINIAN` (`"uk"`), `LANG_POLISH` (`"pl"`), `LANG_CZECH` (`"cs"`), `LANG_HEBREW` (`"he"`), and `DEFAULT_LANGUAGE` (`"en"`).

## Methods
### `getSavedLanguage(Context context)`
- **Description**: Reads and returns the normalized saved language code from `SharedPreferences`, defaulting to English (`"en"`) on first launch.

### `saveLanguage(Context context, String languageCode)`
- **Description**: Normalizes and saves the chosen language code to `SharedPreferences`.

### `setAndApplyLanguage(Context context, String languageCode)`
- **Description**: Persists the selected language and applies it via `AppCompatDelegate.setApplicationLocales` if it differs from the currently active locale.

### `applySavedLanguage(Context context)`
- **Description**: Ensures the stored language preference (defaulting to English) is applied via `AppCompatDelegate`.

### `normalizeLanguageCode(String code)`
- **Description**: Strips region subtags, maps both legacy `"iw"` and BCP-47 `"he"` to `LANG_HEBREW` to prevent locale mismatch loops across Android API levels, and falls back to `DEFAULT_LANGUAGE` for unsupported codes.
