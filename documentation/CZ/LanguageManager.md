# LanguageManager

## Popis
`LanguageManager` je statická pomocná třída odpovědná za ukládání, normalizaci a aplikování zvoleného jazyka rozhraní napříč všemi aktivitami. Využívá `SharedPreferences` (`app_language_prefs`) s výchozí hodnotou **angličtina (`"en"`)** a integruje se s `AppCompatDelegate.setApplicationLocales`.

## Konstanty
- `LANG_ENGLISH` (`"en"`), `LANG_RUSSIAN` (`"ru"`), `LANG_UKRAINIAN` (`"uk"`), `LANG_POLISH` (`"pl"`), `LANG_CZECH` (`"cs"`), `LANG_HEBREW` (`"he"`) a `DEFAULT_LANGUAGE` (`"en"`).

## Metody
### `getSavedLanguage(Context context)`
- **Popis**: Načte a vrátí normalizovaný kód uloženého jazyka ze `SharedPreferences` (při prvním spuštění `"en"`).

### `saveLanguage(Context context, String languageCode)`
- **Popis**: Normalizuje a uloží kód zvoleného jazyka do `SharedPreferences`.

### `setAndApplyLanguage(Context context, String languageCode)`
- **Popis**: Uloží vybraný jazyk a aplikuje jej pomocí `AppCompatDelegate.setApplicationLocales`, pokud se liší od aktuálního jazyka aplikace.

### `applySavedLanguage(Context context)`
- **Popis**: Zajistí aplikování uloženého jazyka (nebo výchozí angličtiny) prostřednictvím `AppCompatDelegate`.

### `normalizeLanguageCode(String code)`
- **Popis**: Odstraní regionální příponu, sjednotí kódy `"iw"` a `"he"` na `LANG_HEBREW` napříč verzemi Androidu a vrátí `DEFAULT_LANGUAGE` pro nepodporované hodnoty.
