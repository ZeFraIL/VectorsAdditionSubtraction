# LanguageActivity

## תיאור
`LanguageActivity` מאפשרת למשתמש לבחור שפת ממשק מתוך 6 שפות נתמכות: **אנגלית** (ברירת מחדל אוטומטית), **רוסית**, **אוקראינית**, **פולנית**, **צ׳כית** ו**עברית**. המסך מציג ספירה לאחור של 6 שניות ופס התקדמות (`activity_language.xml`), שומר את הבחירה לכניסות הבאות דרך `LanguageManager`, ועובר אל `MainActivity` בתום הזמן או בלחיצה על **המשך**.

## מתודות
### `onCreate(Bundle savedInstanceState)`
- **תיאור**: מוודאת החלת השפה השמורה, מגדירה Edge-to-Edge, משחזרת זמן נותר, מסמנת את השפה השמורה ב-`RadioGroup`, מחברת החלפת שפה מיידית בבחירה ומגדירה את כפתור **המשך**.

### `onStart()` / `onStop()`
- **תיאור**: מפעילות ומשהות את `CountDownTimer` בהתאם לנראות המסך למניעת הפעלה ברקע.

### `onSaveInstanceState(Bundle outState)`
- **תיאור**: שומרת את `remainingMillis` כך שבעת יצירה מחדש של ה-Activity לאחר שינוי שפה (כולל מעבר ל-RTL) הספירה לאחור תימשך בצורה חלקה.

### `startCountdown(long durationMs)` / `cancelCountdown()`
- **תיאור**: מנהלות את `CountDownTimer` (במרווחים של 100 מילישניות) לעדכון רציף של השניות הנותרות ושל `LinearProgressIndicator`.

### `updateCountdownUi(long millisLeft)`
- **תיאור**: מעדכנת את הטקסט של הזמן הנותר (`R.string.timer_language_remaining`) ואת פס ההתקדמות.

### `navigateToMain()`
- **תיאור**: מבטלת את הטיימר, פותחת את `MainActivity` וסוגרת את `LanguageActivity`.

### `getRadioButtonIdForLanguage(String)` / `getLanguageForRadioButtonId(int)`
- **תיאור**: ממפות בין קודי השפה של `LanguageManager` (`en`, `ru`, `uk`, `pl`, `cs`, `he`) לבין מזהי ה-`RadioButton`.
