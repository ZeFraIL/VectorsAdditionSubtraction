# SplashActivity

## Popis
`SplashActivity` je spouštěcí vstupní bod aplikace (`MAIN` / `LAUNCHER` v `AndroidManifest.xml`). Zobrazuje logo aplikace (`R.drawable.logo`) ve světelném kruhu na gradientovém EdTech pozadí (`activity_splash.xml`), spouští vestavěné animace příchodu a pulzace a po 5 sekundách automaticky přejde do `LanguageActivity`.

## Metody
### `onCreate(Bundle savedInstanceState)`
- **Popis**: Aplikuje uložený jazyk rozhraní přes `LanguageManager.applySavedLanguage(this)`, povolí zobrazení Edge-to-Edge s okraji systémových lišt, obnoví nebo vypočítá konec 5sekundového intervalu (`splashEndTime`), spustí animace a naplánuje přechod do `LanguageActivity`.

### `startLogoAnimation(ImageView ivLogo, TextView tvAppName)`
- **Popis**: Načte a spustí XML animaci (`R.anim.splash_logo_anim` — prolnutí, zvětšení s přesahem a jemné pootočení) na logu, postupně zobrazí název aplikace a naváže na `startPulseAnimation`.

### `startPulseAnimation(ImageView ivLogo)`
- **Popis**: Spustí plynulou nekonečnou pulzaci měřítka loga (`ObjectAnimator` / `AnimatorSet`) po zbývající dobu úvodní obrazovky.

### `navigateToLanguageSelection()`
- **Popis**: Spustí `LanguageActivity` a ukončí `SplashActivity` pomocí `finish()`.

### `onSaveInstanceState(Bundle outState)`
- **Popis**: Ukládá `splashEndTime`, aby otočení obrazovky nebo změna jazyka neresetovaly 5sekundový časovač.

### `onDestroy()`
- **Popis**: Zruší naplánované úlohy `Handler` i `pulseAnimatorSet` a zabrání únikům paměti.
