# SplashActivity

## Опис
`SplashActivity` — стартова точка входу застосунку (`MAIN` / `LAUNCHER` в `AndroidManifest.xml`). Відображає логотип застосунку (`R.drawable.logo`) у світловому кільці на градієнтному EdTech-фоні (`activity_splash.xml`), запускає вбудовані анімації появи та пульсації й через 5 секунд автоматично переходить до `LanguageActivity`.

## Методи
### `onCreate(Bundle savedInstanceState)`
- **Опис**: Застосовує збережену мову інтерфейсу через `LanguageManager.applySavedLanguage(this)`, вмикає режим Edge-to-Edge із системними відступами, відновлює або обчислює час завершення 5-секундної заставки (`splashEndTime`), запускає анімації та планує перехід до `LanguageActivity`.

### `startLogoAnimation(ImageView ivLogo, TextView tvAppName)`
- **Опис**: Завантажує та запускає XML-анімацію появи (`R.anim.splash_logo_anim` — плавна поява, збільшення з відскоком і легкий поворот) для логотипа, проявляє назву застосунку й запускає `startPulseAnimation`.

### `startPulseAnimation(ImageView ivLogo)`
- **Опис**: Запускає плавну нескінченну пульсацію масштабу логотипа (`ObjectAnimator` / `AnimatorSet`) на решту часу заставки.

### `navigateToLanguageSelection()`
- **Опис**: Відкриває `LanguageActivity` і викликає `finish()`, прибираючи заставку зі стека переходів.

### `onSaveInstanceState(Bundle outState)`
- **Опис**: Зберігає `splashEndTime`, щоб поворот екрана або зміна локалі не скидали 5-секундний таймер.

### `onDestroy()`
- **Опис**: Скасовує заплановані задачі `Handler` та аніматор `pulseAnimatorSet` для запобігання витокам пам’яті.
