# MainActivity

## Description
`MainActivity` is the main workspace activity of the application, launched from `LanguageActivity`. It extends `AppCompatActivity` and serves as the primary host for the Navigation Component (`NavHostFragment`), which manages the display of all exercise fragments (`StartFragment`, `DrawingFragment`, `AdditionFragment`, `SubtractionFragment`, `SummaryFragment`, and `HistoryFragment`).

## Methods
### `onCreate(Bundle savedInstanceState)`
- **Description**: Applies the saved language via `LanguageManager.applySavedLanguage(this)`, enables edge-to-edge display, sets the content view to `activity_main.xml` with the EdTech background, and applies system bar window insets.
