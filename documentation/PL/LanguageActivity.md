# LanguageActivity

## Opis
`LanguageActivity` umożliwia wybór języka interfejsu spośród 6 obsługiwanych opcji: **angielski** (wybór automatyczny domyślny), **rosyjski**, **ukraiński**, **polski**, **czeski** oraz **hebrajski**. Wyświetla 6-sekundowe odliczanie i pasek postępu (`activity_language.xml`), zapamiętuje wybrany język przy ponownych uruchomieniach za pomocą `LanguageManager` i przechodzi do `MainActivity` po zakończeniu czasu lub po kliknięciu **Kontynuuj**.

## Metody
### `onCreate(Bundle savedInstanceState)`
- **Opis**: Zapewnia zastosowanie zapisanego języka, konfiguruje Edge-to-Edge, odtwarza pozostały czas odliczania, zaznacza aktualny język w `RadioGroup`, podłącza natychmiastowe przełączanie języka oraz obsługę przycisku **Kontynuuj**.

### `onStart()` / `onStop()`
- **Opis**: Uruchamiają lub zatrzymują `CountDownTimer` zależnie od widoczności aktywności, aby zapobiec przejściu w tle.

### `onSaveInstanceState(Bundle outState)`
- **Opis**: Zapisuje `remainingMillis`, dzięki czemu ponowne utworzenie aktywności po zmianie języka (w tym przejście na RTL dla hebrajskiego) płynnie kontynuuje odliczanie.

### `startCountdown(long durationMs)` / `cancelCountdown()`
- **Opis**: Zarządzają obiektem `CountDownTimer` (interwał 100 ms), aktualizującym liczbę sekund i `LinearProgressIndicator`.

### `updateCountdownUi(long millisLeft)`
- **Opis**: Formatuje pozostałe sekundy (`R.string.timer_language_remaining`) i aktualizuje pasek postępu.

### `navigateToMain()`
- **Opis**: Anuluje licznik, uruchamia `MainActivity` i zamyka `LanguageActivity`.

### `getRadioButtonIdForLanguage(String)` / `getLanguageForRadioButtonId(int)`
- **Opis**: Mapują kody języków `LanguageManager` (`en`, `ru`, `uk`, `pl`, `cs`, `he`) na identyfikatory `RadioButton` i odwrotnie.
