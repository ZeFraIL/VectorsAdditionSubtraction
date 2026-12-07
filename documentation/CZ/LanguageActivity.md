# LanguageActivity

## Popis
`LanguageActivity` umožňuje uživateli vybrat jazyk rozhraní ze 6 podporovaných možností: **angličtina** (automatická výchozí volba), **ruština**, **ukrajinština**, **polština**, **čeština** a **hebrejština**. Zobrazuje 6sekundový odpočet a indikátor průběhu (`activity_language.xml`), ukládá zvolený jazyk pro opakované spuštění pomocí `LanguageManager` a po vypršení času nebo klepnutí na **Pokračovat** přechází do `MainActivity`.

## Metody
### `onCreate(Bundle savedInstanceState)`
- **Popis**: Zajistí aplikování uloženého jazyka, nastaví Edge-to-Edge, obnoví zbývající čas odpočtu, označí uložený jazyk v `RadioGroup`, napojí okamžité přepínání jazyka a tlačítko **Pokračovat**.

### `onStart()` / `onStop()`
- **Popis**: Spouštějí a zastavují `CountDownTimer` podle viditelnosti obrazovky, aby nedošlo k přechodu na pozadí.

### `onSaveInstanceState(Bundle outState)`
- **Popis**: Ukládá `remainingMillis`, takže znovuvytvoření aktivity po přepnutí jazyka (včetně přepnutí na RTL pro hebrejštinu) plynule pokračuje v odpočtu.

### `startCountdown(long durationMs)` / `cancelCountdown()`
- **Popis**: Řídí `CountDownTimer` (krok 100 ms) pro plynulou aktualizaci zbývajících sekund a `LinearProgressIndicator`.

### `updateCountdownUi(long millisLeft)`
- **Popis**: Formátuje zbývající sekundy (`R.string.timer_language_remaining`) a aktualizuje indikátor průběhu.

### `navigateToMain()`
- **Popis**: Zruší odpočet, spustí `MainActivity` a ukončí `LanguageActivity`.

### `getRadioButtonIdForLanguage(String)` / `getLanguageForRadioButtonId(int)`
- **Popis**: Převádějí kódy jazyků `LanguageManager` (`en`, `ru`, `uk`, `pl`, `cs`, `he`) na ID komponent `RadioButton` a zpět.
