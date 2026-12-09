# MainActivity

## Описание
`MainActivity` — основная рабочая активность приложения, запускаемая после `LanguageActivity`. Наследует `AppCompatActivity`, содержит верхнюю панель `MaterialToolbar`, связанную с Jetpack Navigation (`NavHostFragment` внутри `FragmentContainerView`), и глобальное меню (`menu_main.xml`) для быстрого перехода к **Рисованию векторов**, **Тренажёру**, **Истории**, переключения **Языка интерфейса** на лету через подменю и **Завершения работы** с диалогом подтверждения.

## Методы
### `onCreate(Bundle savedInstanceState)`
- **Описание**: Применяет сохранённый язык через `LanguageManager.applySavedLanguage(this)`, включает edge-to-edge режим, распределяет системные отступы между `topAppBar` (`MaterialToolbar`) и `FragmentContainerView`, а также связывает панель с `NavController` через `NavigationUI.setupActionBarWithNavController` (`startFragment` — корневой экран).

### `onSupportNavigateUp()`
- **Описание**: Обрабатывает кнопку «Назад» в `MaterialToolbar` через `NavigationUI.navigateUp`.

### `onCreateOptionsMenu(Menu)` / `onPrepareOptionsMenu(Menu)` / `onMenuOpened(int, Menu)`
- **Описание**: Загружает `R.menu.menu_main`, включает разделители групп (`MenuCompat.setGroupDividerEnabled`), отмечает активный язык в подменю и отменяет таймер автозапуска `StartFragment` при открытии меню.

### `onOptionsItemSelected(MenuItem)`
- **Описание**: Обрабатывает пункты меню: `navigateToTopLevelMode` (Рисование / Тренажёр с `launchSingleTop` и `popUpTo`), `navigateToHistory`, `switchLanguage` (`LanguageManager.setAndApplyLanguage`) и `showExitConfirmationDialog`.

### `showExitConfirmationDialog()`
- **Описание**: Показывает Material 3 диалог подтверждения выхода и корректно закрывает приложение через `finishAffinity()`.
