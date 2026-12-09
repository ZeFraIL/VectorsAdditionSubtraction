# MainActivity

## Опис
`MainActivity` — основна робоча активність застосунку, що запускається після `LanguageActivity`. Успадковує `AppCompatActivity`, містить верхню панель `MaterialToolbar`, пов'язану з Jetpack Navigation (`NavHostFragment` усередині `FragmentContainerView`), та глобальне меню (`menu_main.xml`) для швидкого переходу до **Малювання векторів**, **Тренажера**, **Історії**, перемикання **Мови інтерфейсу** на льоту через підменю й **Завершення роботи** з діалогом підтвердження.

## Методи
### `onCreate(Bundle savedInstanceState)`
- **Опис**: застосовує збережену мову через `LanguageManager.applySavedLanguage(this)`, вмикає режим edge-to-edge, розподіляє системні відступи між `topAppBar` (`MaterialToolbar`) і `FragmentContainerView` та зв'язує панель із `NavController` через `NavigationUI.setupActionBarWithNavController` (`startFragment` — кореневий екран).

### `onSupportNavigateUp()`
- **Опис**: обробляє кнопку «Назад» у `MaterialToolbar` через `NavigationUI.navigateUp`.

### `onCreateOptionsMenu(Menu)` / `onPrepareOptionsMenu(Menu)` / `onMenuOpened(int, Menu)`
- **Опис**: завантажує `R.menu.menu_main`, вмикає роздільники груп (`MenuCompat.setGroupDividerEnabled`), позначає активну мову в підменю та скасовує таймер автозапуску `StartFragment` при відкритті меню.

### `onOptionsItemSelected(MenuItem)`
- **Опис**: спрямовує дії меню до `navigateToTopLevelMode` (Малювання / Тренажер із `launchSingleTop` і `popUpTo`), `navigateToHistory`, `switchLanguage` (`LanguageManager.setAndApplyLanguage`) і `showExitConfirmationDialog`.

### `showExitConfirmationDialog()`
- **Опис**: показує Material 3 діалог підтвердження виходу та коректно закриває застосунок через `finishAffinity()`.
