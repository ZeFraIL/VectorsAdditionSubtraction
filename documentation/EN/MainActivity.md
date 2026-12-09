# MainActivity

## Description
`MainActivity` is the main workspace activity of the application, launched from `LanguageActivity`. It extends `AppCompatActivity`, hosts a top `MaterialToolbar` connected to Jetpack Navigation (`NavHostFragment` inside `FragmentContainerView`), and provides a global options menu (`menu_main.xml`) for jumping to **Draw Vectors**, **Practice Mode**, or **History**, switching the **Interface Language** live via a single-choice submenu, or closing the app via a confirmation dialog.

## Methods
### `onCreate(Bundle savedInstanceState)`
- **Description**: Applies the saved locale via `LanguageManager.applySavedLanguage(this)`, enables edge-to-edge display, binds `topAppBar` (`MaterialToolbar`) and `FragmentContainerView` insets, and wires `NavigationUI.setupActionBarWithNavController` with `startFragment` as the top-level destination.

### `onSupportNavigateUp()`
- **Description**: Handles toolbar Back/Up navigation through `NavigationUI.navigateUp`.

### `onCreateOptionsMenu(Menu)` / `onPrepareOptionsMenu(Menu)` / `onMenuOpened(int, Menu)`
- **Description**: Inflates `R.menu.menu_main`, enables Material group dividers (`MenuCompat.setGroupDividerEnabled`), checks the active UI language inside the language submenu, and cancels `StartFragment`'s auto-start countdown if open.

### `onOptionsItemSelected(MenuItem)`
- **Description**: Dispatches menu actions to `navigateToTopLevelMode` (Drawing / Practice with `launchSingleTop` and `popUpTo`), `navigateToHistory`, `switchLanguage` (`LanguageManager.setAndApplyLanguage`), and `showExitConfirmationDialog`.

### `showExitConfirmationDialog()`
- **Description**: Displays a Material 3 confirmation dialog and closes the application cleanly via `finishAffinity()`.
