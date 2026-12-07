# MainActivity

## Opis
`MainActivity` to główna aktywność robocza aplikacji otwierana po `LanguageActivity`. Dziedziczy po `AppCompatActivity` i pełni rolę hosta dla Navigation Component (`NavHostFragment`), zarządzając przejściami między fragmentami ćwiczenia (`StartFragment`, `DrawingFragment`, `AdditionFragment`, `SubtractionFragment`, `SummaryFragment`, `HistoryFragment`).

## Metody
### `onCreate(Bundle savedInstanceState)`
- **Opis**: Stosuje zapisany język przez `LanguageManager.applySavedLanguage(this)`, włącza wyświetlanie Edge-to-Edge, ustawia układ `activity_main.xml` z tłem EdTech i dopasowuje odstępy pasków systemowych (`WindowInsetsCompat`).
