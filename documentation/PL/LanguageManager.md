# LanguageManager

## Opis
`LanguageManager` to statyczna klasa pomocnicza odpowiedzialna za zapisywanie, normalizację i stosowanie wybranego języka interfejsu we wszystkich aktywnościach. Korzysta z `SharedPreferences` (`app_language_prefs`) z domyślną wartością **angielski (`"en"`)** oraz integruje się z `AppCompatDelegate.setApplicationLocales`.

## Stałe
- `LANG_ENGLISH` (`"en"`), `LANG_RUSSIAN` (`"ru"`), `LANG_UKRAINIAN` (`"uk"`), `LANG_POLISH` (`"pl"`), `LANG_CZECH` (`"cs"`), `LANG_HEBREW` (`"he"`) oraz `DEFAULT_LANGUAGE` (`"en"`).

## Metody
### `getSavedLanguage(Context context)`
- **Opis**: Odczytuje i zwraca znormalizowany kod zapisanego języka z `SharedPreferences` (przy pierwszym uruchomieniu `"en"`).

### `saveLanguage(Context context, String languageCode)`
- **Opis**: Normalizuje i zapisuje kod wybranego języka w `SharedPreferences`.

### `setAndApplyLanguage(Context context, String languageCode)`
- **Opis**: Zapisuje wybrany język i stosuje go przez `AppCompatDelegate.setApplicationLocales`, jeśli różni się od bieżącej lokalizacji aplikacji.

### `applySavedLanguage(Context context)`
- **Opis**: Gwarantuje zastosowanie zapisanego języka (lub domyślnie angielskiego) przez `AppCompatDelegate`.

### `normalizeLanguageCode(String code)`
- **Opis**: Usuwa sufiks regionalny, ujednolica kody `"iw"` i `"he"` do `LANG_HEBREW` w różnych wersjach Androida oraz zwraca `DEFAULT_LANGUAGE` dla nieobsługiwanych kodów.
