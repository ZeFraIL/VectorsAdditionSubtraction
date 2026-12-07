# MainActivity

## תיאור
`MainActivity` היא מסך העבודה הראשי של האפליקציה, הנפתח לאחר `LanguageActivity`. היא יורשת מ-`AppCompatActivity` ומארחת את `NavHostFragment` של Navigation Component לניהול מעברים בין פרגמנטים (`StartFragment`, `DrawingFragment`, `AdditionFragment`, `SubtractionFragment`, `SummaryFragment`, `HistoryFragment`).

## מתודות
### `onCreate(Bundle savedInstanceState)`
- **תיאור**: מחילה את השפה השמורה דרך `LanguageManager.applySavedLanguage(this)`, מפעילה תצוגת Edge-to-Edge, טוענת את `activity_main.xml` עם רקע EdTech ומטפלת בריווח של סרגלי המערכת (`WindowInsetsCompat`).
