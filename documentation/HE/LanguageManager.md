# LanguageManager

## תיאור
`LanguageManager` היא מחלקת עזר סטטית האחראית לשמירה, נרמול והחלה של שפת הממשק שנבחרה בכל ה-Activities. היא משתמשת ב-`SharedPreferences` (`app_language_prefs`) עם **אנגלית (`"en"`)** כברירת מחדל ומשתלבת עם `AppCompatDelegate.setApplicationLocales`.

## קבועים
- `LANG_ENGLISH` (`"en"`), `LANG_RUSSIAN` (`"ru"`), `LANG_UKRAINIAN` (`"uk"`), `LANG_POLISH` (`"pl"`), `LANG_CZECH` (`"cs"`), `LANG_HEBREW` (`"he"`), ו-`DEFAULT_LANGUAGE` (`"en"`).

## מתודות
### `getSavedLanguage(Context context)`
- **תיאור**: קוראת ומחזירה את קוד השפה השמור והמנורמל מ-`SharedPreferences` (ברירת מחדל `"en"` בכניסה ראשונה).

### `saveLanguage(Context context, String languageCode)`
- **תיאור**: מנרמלת ושומרת את קוד השפה ב-`SharedPreferences`.

### `setAndApplyLanguage(Context context, String languageCode)`
- **תיאור**: שומרת את השפה ומחילה אותה דרך `AppCompatDelegate.setApplicationLocales` אם היא שונה מהשפה הפעילה כרגע.

### `applySavedLanguage(Context context)`
- **תיאור**: מוודאת שהשפה השמורה (או אנגלית כברירת מחדל) מוחלת דרך `AppCompatDelegate`.

### `normalizeLanguageCode(String code)`
- **תיאור**: מסירה סיומת אזור, מאחדת את `"iw"` ו-`"he"` אל `LANG_HEBREW` למניעת לולאות רענון בגרסאות אנדרואיד שונות, ומחזירה `DEFAULT_LANGUAGE` עבור ערכים שאינם נתמכים.
