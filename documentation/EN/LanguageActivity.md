# LanguageActivity

## Description
`LanguageActivity` allows the user to select the interface language from 6 supported options: **English** (automatic default), **Russian**, **Ukrainian**, **Polish**, **Czech**, and **Hebrew**. It displays a live 6-second countdown timer and linear progress bar (`activity_language.xml`), persists any chosen language across app restarts via `LanguageManager`, and transitions to `MainActivity` when the countdown ends or when the user taps **Continue**.

## Methods
### `onCreate(Bundle savedInstanceState)`
- **Description**: Ensures the saved language is applied, enables edge-to-edge insets, restores any remaining countdown time across Activity recreations, pre-selects the saved language in `RadioGroup`, wires live locale switching on radio button changes, and sets up the **Continue** button.

### `onStart()` / `onStop()`
- **Description**: Starts/resumes the `CountDownTimer` when visible and cancels it when stopped to prevent background launches.

### `onSaveInstanceState(Bundle outState)`
- **Description**: Saves `remainingMillis` so changing the language (which recreates the Activity with the new locale and RTL direction) seamlessly preserves the remaining countdown time.

### `startCountdown(long durationMs)` / `cancelCountdown()`
- **Description**: Manages the 100 ms tick `CountDownTimer` that updates the remaining seconds text and `LinearProgressIndicator` smoothly until completion.

### `updateCountdownUi(long millisLeft)`
- **Description**: Formats the remaining seconds (`R.string.timer_language_remaining`) and updates the progress bar.

### `navigateToMain()`
- **Description**: Cancels the timer, starts `MainActivity`, and finishes `LanguageActivity`.

### `getRadioButtonIdForLanguage(String)` / `getLanguageForRadioButtonId(int)`
- **Description**: Maps between `LanguageManager` language codes (`en`, `ru`, `uk`, `pl`, `cs`, `he`) and `RadioButton` view IDs.
