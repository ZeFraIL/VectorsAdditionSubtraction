# SplashActivity

## Описание
`SplashActivity` — стартовая точка входа приложения (`MAIN` / `LAUNCHER` в `AndroidManifest.xml`). Отображает логотип приложения (`R.drawable.logo`) в светящемся кольце на градиентном EdTech-фоне (`activity_splash.xml`), запускает встроенные анимации появления и пульсации и через 5 секунд автоматически переходит к `LanguageActivity`.

## Методы
### `onCreate(Bundle savedInstanceState)`
- **Описание**: Применяет сохранённый язык интерфейса через `LanguageManager.applySavedLanguage(this)`, включает режим Edge-to-Edge с системными отступами, восстанавливает или вычисляет момент завершения 5-секундной паузы (`splashEndTime`), запускает анимации и планирует переход к `LanguageActivity`.

### `startLogoAnimation(ImageView ivLogo, TextView tvAppName)`
- **Описание**: Загружает и запускает XML-анимацию появления (`R.anim.splash_logo_anim` — плавное появление, увеличение с отскоком и лёгкий доворот) на логотипе, проявляет название приложения и после окончания запускает `startPulseAnimation`.

### `startPulseAnimation(ImageView ivLogo)`
- **Описание**: Запускает плавную бесконечную пульсацию масштаба логотипа (`ObjectAnimator` / `AnimatorSet`) на оставшееся время показа заставки.

### `navigateToLanguageSelection()`
- **Описание**: Открывает `LanguageActivity` и вызывает `finish()`, чтобы исключить возврат на экран заставки кнопкой «Назад».

### `onSaveInstanceState(Bundle outState)`
- **Описание**: Сохраняет `splashEndTime`, чтобы поворот экрана или пересоздание активности при смене локали не сбрасывали 5-секундный таймер.

### `onDestroy()`
- **Описание**: Отменяет запланированные задачи `Handler` и аниматор `pulseAnimatorSet` для предотвращения утечек памяти.
