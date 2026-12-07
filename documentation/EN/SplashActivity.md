# SplashActivity

## Description
`SplashActivity` is the launcher entry point of the application (`MAIN` / `LAUNCHER` in `AndroidManifest.xml`). It displays the application logo (`R.drawable.logo`) framed in a translucent halo on an EdTech gradient background (`activity_splash.xml`), plays built-in Android entrance and pulse animations, and automatically navigates to `LanguageActivity` after 5 seconds.

## Methods
### `onCreate(Bundle savedInstanceState)`
- **Description**: Applies the saved interface language via `LanguageManager.applySavedLanguage(this)`, enables edge-to-edge layout with system bar insets, restores or computes the 5-second deadline (`splashEndTime`), starts the logo and title animations, and schedules navigation to `LanguageActivity`.

### `startLogoAnimation(ImageView ivLogo, TextView tvAppName)`
- **Description**: Loads and runs the XML entrance animation (`R.anim.splash_logo_anim` — fade-in, overshoot scale, and subtle rotation) on the logo, fades in the app title, and chains into `startPulseAnimation` once the entrance finishes.

### `startPulseAnimation(ImageView ivLogo)`
- **Description**: Runs a smooth infinite reversing scale pulse (`ObjectAnimator` / `AnimatorSet`) on the logo while waiting for the remaining splash duration.

### `navigateToLanguageSelection()`
- **Description**: Launches `LanguageActivity` once and finishes `SplashActivity` so it is removed from the back stack.

### `onSaveInstanceState(Bundle outState)`
- **Description**: Persists `splashEndTime` so configuration changes (such as screen rotation or initial locale switch) do not restart the 5-second timer from zero.

### `onDestroy()`
- **Description**: Cancels pending `Handler` callbacks and the pulse `AnimatorSet` to prevent memory leaks or stray navigation.
