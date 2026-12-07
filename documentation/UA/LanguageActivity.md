# LanguageActivity

## Опис
`LanguageActivity` дозволяє вибрати мову інтерфейсу з 6 підтримуваних варіантів: **англійська** (автоматичний вибір за замовчуванням), **російська**, **українська**, **польська**, **чеська** та **іврит**. Показує 6-секундний зворотний відлік та індикатор прогресу (`activity_language.xml`), зберігає вибір для повторних входів через `LanguageManager` і переходить до `MainActivity` після завершення таймера або натискання «Продовжити».

## Методи
### `onCreate(Bundle savedInstanceState)`
- **Опис**: Застосовує збережену мову, налаштовує Edge-to-Edge відступи, відновлює залишок часу таймера, позначає поточну мову в `RadioGroup`, підключає миттєве перемикання локалі та обробник кнопки «Продовжити».

### `onStart()` / `onStop()`
- **Опис**: Запускають або зупиняють `CountDownTimer` відповідно до видимості екрана, щоб уникнути фонового переходу.

### `onSaveInstanceState(Bundle outState)`
- **Опис**: Зберігає `remainingMillis`, щоб після перестворення активності під час зміни мови (зокрема переходу на RTL для івриту) відлік плавно продовжувався.

### `startCountdown(long durationMs)` / `cancelCountdown()`
- **Опис**: Керують `CountDownTimer` із кроком 100 мс для оновлення тексту секунд і `LinearProgressIndicator`.

### `updateCountdownUi(long millisLeft)`
- **Опис**: Форматує залишок секунд (`R.string.timer_language_remaining`) і оновлює прогрес-бар.

### `navigateToMain()`
- **Опис**: Скасовує таймер, відкриває `MainActivity` і закриває `LanguageActivity`.

### `getRadioButtonIdForLanguage(String)` / `getLanguageForRadioButtonId(int)`
- **Опис**: Перетворюють коди мов `LanguageManager` (`en`, `ru`, `uk`, `pl`, `cs`, `he`) на ідентифікатори `RadioButton` і навпаки.
