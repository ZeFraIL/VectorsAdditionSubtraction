# MainActivity

## الوصف
`MainActivity` هي شاشة العمل الرئيسية للتطبيق ويتم فتحها من `LanguageActivity`. ترث من `AppCompatActivity` وتستضيف `NavHostFragment` الخاص بـ Navigation Component لإدارة التنقل بين شاشات التمرين (`StartFragment`, `DrawingFragment`, `AdditionFragment`, `SubtractionFragment`, `SummaryFragment`, `HistoryFragment`).

## الدوال
### `onCreate(Bundle savedInstanceState)`
- **الوصف**: تطبق اللغة المحفوظة عبر `LanguageManager.applySavedLanguage(this)`، وتفعل عرض Edge-to-Edge، وتضبط الواجهة `activity_main.xml` بخلفية EdTech مع معالجة هوامش أشرطة النظام (`WindowInsetsCompat`).
