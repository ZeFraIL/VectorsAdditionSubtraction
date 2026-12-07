# MainActivity

## Описание
`MainActivity` — основная рабочая активность приложения, открываемая после `LanguageActivity`. Наследуется от `AppCompatActivity` и выступает контейнером для Navigation Component (`NavHostFragment`), управляющего переходами между учебными фрагментами (`StartFragment`, `DrawingFragment`, `AdditionFragment`, `SubtractionFragment`, `SummaryFragment`, `HistoryFragment`).

## Методы
### `onCreate(Bundle savedInstanceState)`
- **Описание**: Применяет сохранённый язык через `LanguageManager.applySavedLanguage(this)`, включает отображение Edge-to-Edge, устанавливает разметку `activity_main.xml` с фоном EdTech и настраивает системные отступы (`WindowInsetsCompat`).
