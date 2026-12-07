# MainActivity

## Опис
`MainActivity` — основна робоча активність застосунку, яка відкривається після `LanguageActivity`. Успадковується від `AppCompatActivity` і слугує контейнером для Navigation Component (`NavHostFragment`), що керує переходами між фрагментами вправи (`StartFragment`, `DrawingFragment`, `AdditionFragment`, `SubtractionFragment`, `SummaryFragment`, `HistoryFragment`).

## Методи
### `onCreate(Bundle savedInstanceState)`
- **Опис**: Застосовує збережену мову через `LanguageManager.applySavedLanguage(this)`, вмикає режим Edge-to-Edge, встановлює розмітку `activity_main.xml` із фоном EdTech і налаштовує відступи системних панелей (`WindowInsetsCompat`).
