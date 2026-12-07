# SplashActivity

## Opis
`SplashActivity` to główny punkt wejścia aplikacji (`MAIN` / `LAUNCHER` w `AndroidManifest.xml`). Wyświetla logo aplikacji (`R.drawable.logo`) w świetlistej obwódce na gradientowym tle EdTech (`activity_splash.xml`), odtwarza wbudowane animacje wejścia oraz pulsowania i po 5 sekundach automatycznie przechodzi do `LanguageActivity`.

## Metody
### `onCreate(Bundle savedInstanceState)`
- **Opis**: Stosuje zapisany język interfejsu przez `LanguageManager.applySavedLanguage(this)`, włącza tryb Edge-to-Edge z marginesami pasków systemowych, odtwarza lub wyznacza czas zakończenia 5-sekundowej pauzy (`splashEndTime`), uruchamia animacje i planuje przejście do `LanguageActivity`.

### `startLogoAnimation(ImageView ivLogo, TextView tvAppName)`
- **Opis**: Ładuje i uruchamia animację XML (`R.anim.splash_logo_anim` — pojawienie, skalowanie z odbiciem i lekki obrót) na logo, stopniowo ujawnia nazwę aplikacji i po zakończeniu uruchamia `startPulseAnimation`.

### `startPulseAnimation(ImageView ivLogo)`
- **Opis**: Uruchamia płynne nieskończone pulsowanie skali logo (`ObjectAnimator` / `AnimatorSet`) na pozostały czas trwania ekranu powitalnego.

### `navigateToLanguageSelection()`
- **Opis**: Otwiera `LanguageActivity` i wywołuje `finish()`, usuwając ekran powitalny ze stosu.

### `onSaveInstanceState(Bundle outState)`
- **Opis**: Zapisuje `splashEndTime`, aby obrót ekranu lub zmiana języka nie resetowały 5-sekundowego licznika.

### `onDestroy()`
- **Opis**: Anuluje zaplanowane zadania `Handler` oraz `pulseAnimatorSet`, zapobiegając wyciekom pamięci.
