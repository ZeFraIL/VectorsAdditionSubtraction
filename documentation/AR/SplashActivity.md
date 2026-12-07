# SplashActivity

## الوصف
`SplashActivity` هي نقطة الدخول الرئيسية للتطبيق (`MAIN` / `LAUNCHER` في `AndroidManifest.xml`). تعرض شعار التطبيق (`R.drawable.logo`) داخل هالة شفافة على خلفية متدرجة بنمط EdTech (`activity_splash.xml`)، وتشغل رسومًا متحركة مدمجة للظهور والنبض، ثم تنتقل تلقائيًا إلى `LanguageActivity` بعد 5 ثوانٍ.

## الدوال
### `onCreate(Bundle savedInstanceState)`
- **الوصف**: تطبق اللغة المحفوظة عبر `LanguageManager.applySavedLanguage(this)`، وتفعل عرض Edge-to-Edge مع هوامش أشرطة النظام، وتستعيد أو تحسب وقت الانتهاء (`splashEndTime`)، وتبدأ الرسوم المتحركة وتجدول الانتقال إلى `LanguageActivity`.

### `startLogoAnimation(ImageView ivLogo, TextView tvAppName)`
- **الوصف**: تحمل وتشغل رسوم XML المتحركة (`R.anim.splash_logo_anim` — تلاشي وتكبير بارتداد ودوران خفيف) على الشعار، وتظهر اسم التطبيق تدريجيًا ثم تشغل `startPulseAnimation`.

### `startPulseAnimation(ImageView ivLogo)`
- **الوصف**: تشغل نبض تكبير/تصغير سلس ومستمر (`ObjectAnimator` / `AnimatorSet`) على الشعار طوال المدة المتبقية.

### `navigateToLanguageSelection()`
- **الوصف**: تفتح `LanguageActivity` وتغلق `SplashActivity` عبر `finish()`.

### `onSaveInstanceState(Bundle outState)`
- **الوصف**: تحفظ `splashEndTime` لمنع إعادة ضبط مؤقت الـ 5 ثوانٍ عند تدوير الشاشة أو تغيير اللغة.

### `onDestroy()`
- **الوصف**: تلغي مهام `Handler` والرسوم المتحركة `pulseAnimatorSet` لمنع تسرب الذاكرة.
