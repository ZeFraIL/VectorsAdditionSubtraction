# MainActivity

## Popis
`MainActivity` je hlavní pracovní aktivita aplikace spouštěná z `LanguageActivity`. Dědí z `AppCompatActivity` a slouží jako hostitel pro Navigation Component (`NavHostFragment`), který řídí přechody mezi fragmenty cvičení (`StartFragment`, `DrawingFragment`, `AdditionFragment`, `SubtractionFragment`, `SummaryFragment`, `HistoryFragment`).

## Metody
### `onCreate(Bundle savedInstanceState)`
- **Popis**: Aplikuje uložený jazyk přes `LanguageManager.applySavedLanguage(this)`, povolí Edge-to-Edge zobrazení, nastaví rozvržení `activity_main.xml` s EdTech pozadím a aplikuje okraje systémových lišt (`WindowInsetsCompat`).
