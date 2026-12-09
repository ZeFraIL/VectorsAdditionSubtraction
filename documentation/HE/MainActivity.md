# MainActivity

## תיאור
`MainActivity` היא אקטיביטי העבודה הראשית של האפליקציה, הנפתחת לאחר `LanguageActivity`. היא יורשת מ-`AppCompatActivity`, מארחת סרגל עליון `MaterialToolbar` המחובר ל-Jetpack Navigation (`NavHostFragment` בתוך `FragmentContainerView`), ומספקת תפריט גלובלי (`menu_main.xml`) למעבר מהיר אל **ציור וקטורים**, **מצב תרגול** ו**היסטוריה**, להחלפת **שפת הממשק** בזמן אמת דרך תת-תפריט בחירה יחידה, ול**יציאה** מהאפליקציה עם דיאלוג אישור.

## מתודות
### `onCreate(Bundle savedInstanceState)`
- **תיאור**: מחילה את השפה השמורה דרך `LanguageManager.applySavedLanguage(this)`, מפעילה מצב edge-to-edge, מגדירה מרווחי מערכת ל-`topAppBar` (`MaterialToolbar`) ול-`FragmentContainerView`, ומחברת את הסרגל ל-`NavController` באמצעות `NavigationUI.setupActionBarWithNavController` כאשר `startFragment` הוא מסך הבית הראשי.

### `onSupportNavigateUp()`
- **תיאור**: מטפלת בניווט חזרה מהסרגל העליון באמצעות `NavigationUI.navigateUp`.

### `onCreateOptionsMenu(Menu)` / `onPrepareOptionsMenu(Menu)` / `onMenuOpened(int, Menu)`
- **תיאור**: טוענות את `R.menu.menu_main`, מפעילות קווי הפרדה בין קבוצות (`MenuCompat.setGroupDividerEnabled`), מסמנות את השפה הפעילה בתת-התפריט ומבטלות את טיימר ההפעלה האוטומטית של `StartFragment` בעת פתיחת התפריט.

### `onOptionsItemSelected(MenuItem)`
- **תיאור**: מפנה את פעולות התפריט אל `navigateToTopLevelMode` (ציור / תרגול עם `launchSingleTop` ו-`popUpTo`), `navigateToHistory`, `switchLanguage` (`LanguageManager.setAndApplyLanguage`) ו-`showExitConfirmationDialog`.

### `showExitConfirmationDialog()`
- **תיאור**: מציגה דיאלוג אישור Material 3 וסוגרת את האפליקציה בצורה נקייה דרך `finishAffinity()`.
