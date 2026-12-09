# MainActivity

## الوصف
`MainActivity` هي النشاط الرئيسي لمساحة العمل في التطبيق وتُطلق بعد `LanguageActivity`. تمتد من `AppCompatActivity`، وتستضيف شريطاً علوياً `MaterialToolbar` مرتبطاً بـ Jetpack Navigation (`NavHostFragment` داخل `FragmentContainerView`)، وتوفّر قائمة عامة (`menu_main.xml`) للانتقال السريع إلى **رسم المتجهات** أو **وضع التدريب** أو **السجل**، وتبديل **لغة الواجهة** فورياً عبر قائمة فرعية ذات اختيار مفرد، أو **إنهاء التطبيق** عبر حوار تأكيد.

## الدوال
### `onCreate(Bundle savedInstanceState)`
- **الوصف**: تطبّق اللغة المحفوظة عبر `LanguageManager.applySavedLanguage(this)`، وتفعّل عرض edge-to-edge، وتوزّع هوامش شريط النظام على `topAppBar` (`MaterialToolbar`) و`FragmentContainerView`، وتربط الشريط بـ `NavController` عبر `NavigationUI.setupActionBarWithNavController` مع اعتبار `startFragment` الشاشة الجذرية.

### `onSupportNavigateUp()`
- **الوصف**: تعالج زر الرجوع في شريط الأدوات عبر `NavigationUI.navigateUp`.

### `onCreateOptionsMenu(Menu)` / `onPrepareOptionsMenu(Menu)` / `onMenuOpened(int, Menu)`
- **الوصف**: تضخّم `R.menu.menu_main`، وتفعّل فواصل المجموعات (`MenuCompat.setGroupDividerEnabled`)، وتحدّد اللغة النشطة داخل القائمة الفرعية، وتلغي مؤقت البدء التلقائي في `StartFragment` عند فتح القائمة.

### `onOptionsItemSelected(MenuItem)`
- **الوصف**: توجّه عناصر القائمة إلى `navigateToTopLevelMode` (الرسم / التدريب مع `launchSingleTop` و`popUpTo`) و`navigateToHistory` و`switchLanguage` (`LanguageManager.setAndApplyLanguage`) و`showExitConfirmationDialog`.

### `showExitConfirmationDialog()`
- **الوصف**: تعرض حوار تأكيد Material 3 وتغلق التطبيق بأمان عبر `finishAffinity()`.
