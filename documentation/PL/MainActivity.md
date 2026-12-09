# MainActivity

## Opis
`MainActivity` to główna aktywność robocza aplikacji uruchamiana po `LanguageActivity`. Rozszerza `AppCompatActivity`, udostępnia górny pasek `MaterialToolbar` połączony z Jetpack Navigation (`NavHostFragment` wewnątrz `FragmentContainerView`) oraz globalne menu (`menu_main.xml`) umożliwiające szybkie przejście do **Rysowania wektorów**, **Trybu treningu**, **Historii**, zmianę **Języka interfejsu** w locie przez podmenu pojedynczego wyboru oraz **Zakończenie aplikacji** z oknem potwierdzenia.

## Metody
### `onCreate(Bundle savedInstanceState)`
- **Opis**: stosuje zapisany język przez `LanguageManager.applySavedLanguage(this)`, włącza tryb edge-to-edge, przypisuje marginesy systemowe do `topAppBar` (`MaterialToolbar`) i `FragmentContainerView` oraz łączy pasek z `NavController` przez `NavigationUI.setupActionBarWithNavController` (`startFragment` jako ekran główny).

### `onSupportNavigateUp()`
- **Opis**: obsługuje przycisk cofania na pasku narzędzi za pomocą `NavigationUI.navigateUp`.

### `onCreateOptionsMenu(Menu)` / `onPrepareOptionsMenu(Menu)` / `onMenuOpened(int, Menu)`
- **Opis**: ładuje `R.menu.menu_main`, włącza separatory grup (`MenuCompat.setGroupDividerEnabled`), zaznacza aktywny język w podmenu i anuluje licznik autostartu `StartFragment` przy otwarciu menu.

### `onOptionsItemSelected(MenuItem)`
- **Opis**: kieruje akcje menu do `navigateToTopLevelMode` (Rysowanie / Trening z `launchSingleTop` i `popUpTo`), `navigateToHistory`, `switchLanguage` (`LanguageManager.setAndApplyLanguage`) oraz `showExitConfirmationDialog`.

### `showExitConfirmationDialog()`
- **Opis**: wyświetla okno potwierdzenia Material 3 i bezpiecznie zamyka aplikację za pomocą `finishAffinity()`.
