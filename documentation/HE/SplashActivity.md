# SplashActivity

## תיאור
`SplashActivity` היא נקודת הכניסה הראשית של האפליקציה (`MAIN` / `LAUNCHER` ב-`AndroidManifest.xml`). היא מציגה את לוגו האפליקציה (`R.drawable.logo`) בתוך הילה שקופה למחצה על רקע גרדיאנט EdTech (`activity_splash.xml`), מפעילה אנימציות כניסה ופעימה מובנות ועוברת אוטומטית אל `LanguageActivity` לאחר 5 שניות.

## מתודות
### `onCreate(Bundle savedInstanceState)`
- **תיאור**: מחילה את השפה השמורה באמצעות `LanguageManager.applySavedLanguage(this)`, מפעילה Edge-to-Edge עם ריווח לסרגלי המערכת, משחזרת או מחשבת את מועד הסיום (`splashEndTime`), מפעילה את האנימציות ומתזמנת מעבר אל `LanguageActivity`.

### `startLogoAnimation(ImageView ivLogo, TextView tvAppName)`
- **תיאור**: טוענת ומפעילה את אנימציית ה-XML (`R.anim.splash_logo_anim` — הופעה הדרגתית, הגדלה עם Overshoot וסיבוב עדין) על הלוגו, חושפת בהדרגה את שם האפליקציה ועוברת אל `startPulseAnimation`.

### `startPulseAnimation(ImageView ivLogo)`
- **תיאור**: מפעילה אנימציית פעימת קנה מידה עדינה ומתמשכת (`ObjectAnimator` / `AnimatorSet`) עד סיום 5 השניות.

### `navigateToLanguageSelection()`
- **תיאור**: פותחת את `LanguageActivity` וסוגרת את `SplashActivity` (`finish()`).

### `onSaveInstanceState(Bundle outState)`
- **תיאור**: שומרת את `splashEndTime` כדי ששינוי תצורה או סיבוב מסך לא יאפסו את הטיימר.

### `onDestroy()`
- **תיאור**: מבטלת משימות `Handler` ואת `pulseAnimatorSet` למניעת דליפות זיכרון.
