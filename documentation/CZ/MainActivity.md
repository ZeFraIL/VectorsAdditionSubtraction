# MainActivity

## Popis
`MainActivity` je hlavní pracovní aktivita aplikace spouštěná po `LanguageActivity`. Dědí z `AppCompatActivity`, obsahuje horní lištu `MaterialToolbar` propojenou s Jetpack Navigation (`NavHostFragment` uvnitř `FragmentContainerView`) a globální menu (`menu_main.xml`) pro rychlý přechod na **Kreslení vektorů**, **Procvičování**, **Historii**, přepínání **Jazyka rozhraní** za běhu přes podmenu s jednou volbou a **Ukončení aplikace** s potvrzovacím dialogem.

## Metody
### `onCreate(Bundle savedInstanceState)`
- **Popis**: aplikuje uložený jazyk přes `LanguageManager.applySavedLanguage(this)`, zapíná režim edge-to-edge, přiřazuje systémové odsazení pro `topAppBar` (`MaterialToolbar`) a `FragmentContainerView` a propojuje lištu s `NavController` přes `NavigationUI.setupActionBarWithNavController` (`startFragment` jako kořenová obrazovka).

### `onSupportNavigateUp()`
- **Popis**: obsluhuje tlačítko zpět v horní liště pomocí `NavigationUI.navigateUp`.

### `onCreateOptionsMenu(Menu)` / `onPrepareOptionsMenu(Menu)` / `onMenuOpened(int, Menu)`
- **Popis**: načítá `R.menu.menu_main`, povoluje oddělovače skupin (`MenuCompat.setGroupDividerEnabled`), označuje aktivní jazyk v podmenu a ruší odpočet automatického startu `StartFragment` při otevření menu.

### `onOptionsItemSelected(MenuItem)`
- **Popis**: směruje položky menu na `navigateToTopLevelMode` (Kreslení / Procvičování s `launchSingleTop` a `popUpTo`), `navigateToHistory`, `switchLanguage` (`LanguageManager.setAndApplyLanguage`) a `showExitConfirmationDialog`.

### `showExitConfirmationDialog()`
- **Popis**: zobrazí Material 3 potvrzovací dialog a čistě ukončí aplikaci pomocí `finishAffinity()`.
