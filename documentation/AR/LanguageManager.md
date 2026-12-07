# LanguageManager

## الوصف
`LanguageManager` هي فئة مساعدة ثابتة مسؤولة عن حفظ وتوحيد وتطبيق لغة الواجهة المختارة عبر جميع الأنشطة. تستخدم `SharedPreferences` (`app_language_prefs`) مع **الإنجليزية (`"en"`)** كقيمة افتراضية، وتتكامل مع `AppCompatDelegate.setApplicationLocales`.

## الثوابت
- `LANG_ENGLISH` (`"en"`), `LANG_RUSSIAN` (`"ru"`), `LANG_UKRAINIAN` (`"uk"`), `LANG_POLISH` (`"pl"`), `LANG_CZECH` (`"cs"`), `LANG_HEBREW` (`"he"`)، و`DEFAULT_LANGUAGE` (`"en"`).

## الدوال
### `getSavedLanguage(Context context)`
- **الوصف**: تقرأ وتعيد رمز اللغة المحفوظ والموحد من `SharedPreferences` (افتراضيًا `"en"` عند التشغيل الأول).

### `saveLanguage(Context context, String languageCode)`
- **الوصف**: توحد وتحفظ رمز اللغة المختارة في `SharedPreferences`.

### `setAndApplyLanguage(Context context, String languageCode)`
- **الوصف**: تحفظ اللغة وتطبقها عبر `AppCompatDelegate.setApplicationLocales` إذا اختلفت عن اللغة النشطة حاليًا.

### `applySavedLanguage(Context context)`
- **الوصف**: تضمن تطبيق اللغة المحفوظة (أو الإنجليزية افتراضيًا) عبر `AppCompatDelegate`.

### `normalizeLanguageCode(String code)`
- **الوصف**: تزيل لاحقة المنطقة وتوحد `"iw"` و`"he"` إلى `LANG_HEBREW` لمنع حلقات إعادة الإنشاء عبر إصدارات أندرويد، وتعيد `DEFAULT_LANGUAGE` للرموز غير المدعومة.
