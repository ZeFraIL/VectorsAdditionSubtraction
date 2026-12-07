# LanguageActivity

## الوصف
تتيح `LanguageActivity` للمستخدم اختيار لغة الواجهة من بين 6 لغات مدعومة: **الإنجليزية** (الاختيار التلقائي الافتراضي)، **الروسية**، **الأوكرانية**، **البولندية**، **التشيكية** و**العبرية**. تعرض مؤقت عد تنازلي لمدة 6 ثوانٍ وشريط تقدم (`activity_language.xml`)، وتحفظ اللغة المختارة للزيارات التالية عبر `LanguageManager`، وتنتقل إلى `MainActivity` عند انتهاء الوقت أو النقر على **متابعة**.

## الدوال
### `onCreate(Bundle savedInstanceState)`
- **الوصف**: تضمن تطبيق اللغة المحفوظة، وتفعل هوامش Edge-to-Edge، وتستعيد الوقت المتبقي، وتحدد اللغة المحفوظة في `RadioGroup`، وتربط التبديل الفوري للغة وزر المتابعة.

### `onStart()` / `onStop()`
- **الوصف**: تبدأ وتوقف `CountDownTimer` وفق حالة ظهور الشاشة لمنع الانتقال في الخلفية.

### `onSaveInstanceState(Bundle outState)`
- **الوصف**: تحفظ `remainingMillis` بحيث يستمر العد التنازلي بسلاسة عند إعادة إنشاء النشاط بعد تغيير اللغة.

### `startCountdown(long durationMs)` / `cancelCountdown()`
- **الوصف**: تدير `CountDownTimer` (كل 100 مللي ثانية) لتحديث نص الثواني المتبقية ومؤشر `LinearProgressIndicator`.

### `updateCountdownUi(long millisLeft)`
- **الوصف**: تنسق عدد الثواني المتبقية (`R.string.timer_language_remaining`) وتحدث شريط التقدم.

### `navigateToMain()`
- **الوصف**: تلغي المؤقت وتفتح `MainActivity` وتغلق `LanguageActivity`.

### `getRadioButtonIdForLanguage(String)` / `getLanguageForRadioButtonId(int)`
- **الوصف**: تحول بين رموز لغات `LanguageManager` (`en`, `ru`, `uk`, `pl`, `cs`, `he`) ومعرفات `RadioButton`.
