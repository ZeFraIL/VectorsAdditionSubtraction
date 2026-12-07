package zeev.fraiman.vectorsadditionsubtraction;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.LinearProgressIndicator;

public class LanguageActivity extends AppCompatActivity {

    private static final long SELECTION_TIMEOUT_MS = 6000L;
    private static final long COUNTDOWN_INTERVAL_MS = 100L;
    private static final String KEY_REMAINING_MS = "remaining_ms";

    private TextView tvCountdown;
    private LinearProgressIndicator progressCountdown;
    private CountDownTimer countDownTimer;

    private long remainingMillis = SELECTION_TIMEOUT_MS;
    private boolean navigated = false;
    private boolean isInitializingRadioGroup = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LanguageManager.applySavedLanguage(this);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_language);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.language_root), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        if (savedInstanceState != null) {
            remainingMillis = savedInstanceState.getLong(KEY_REMAINING_MS, SELECTION_TIMEOUT_MS);
        }

        tvCountdown = findViewById(R.id.tvCountdown);
        progressCountdown = findViewById(R.id.progressCountdown);
        RadioGroup rgLanguages = findViewById(R.id.rgLanguages);
        MaterialButton btnContinue = findViewById(R.id.btnContinue);

        progressCountdown.setMax((int) SELECTION_TIMEOUT_MS);
        updateCountdownUi(remainingMillis);

        String savedLanguage = LanguageManager.getSavedLanguage(this);
        isInitializingRadioGroup = true;
        rgLanguages.check(getRadioButtonIdForLanguage(savedLanguage));
        isInitializingRadioGroup = false;

        rgLanguages.setOnCheckedChangeListener((group, checkedId) -> {
            if (isInitializingRadioGroup) {
                return;
            }
            String chosenLanguage = getLanguageForRadioButtonId(checkedId);
            LanguageManager.setAndApplyLanguage(this, chosenLanguage);
        });

        btnContinue.setOnClickListener(v -> navigateToMain());
    }

    @Override
    protected void onStart() {
        super.onStart();
        if (!navigated) {
            startCountdown(remainingMillis);
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
        cancelCountdown();
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putLong(KEY_REMAINING_MS, remainingMillis);
    }

    private void startCountdown(long durationMs) {
        cancelCountdown();
        if (durationMs <= 0L) {
            navigateToMain();
            return;
        }
        updateCountdownUi(durationMs);
        countDownTimer = new CountDownTimer(durationMs, COUNTDOWN_INTERVAL_MS) {
            @Override
            public void onTick(long millisUntilFinished) {
                remainingMillis = millisUntilFinished;
                updateCountdownUi(millisUntilFinished);
            }

            @Override
            public void onFinish() {
                remainingMillis = 0L;
                updateCountdownUi(0L);
                navigateToMain();
            }
        }.start();
    }

    private void cancelCountdown() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
            countDownTimer = null;
        }
    }

    private void updateCountdownUi(long millisLeft) {
        int secondsLeft = (int) Math.ceil(millisLeft / 1000.0);
        tvCountdown.setText(getString(R.string.timer_language_remaining, Math.max(0, secondsLeft)));
        progressCountdown.setProgress((int) Math.max(0L, Math.min(SELECTION_TIMEOUT_MS, millisLeft)));
    }

    private void navigateToMain() {
        if (navigated || isFinishing() || isDestroyed()) {
            return;
        }
        navigated = true;
        cancelCountdown();
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
        finish();
    }

    @IdRes
    private int getRadioButtonIdForLanguage(@NonNull String languageCode) {
        switch (languageCode) {
            case LanguageManager.LANG_RUSSIAN:
                return R.id.rbRussian;
            case LanguageManager.LANG_UKRAINIAN:
                return R.id.rbUkrainian;
            case LanguageManager.LANG_POLISH:
                return R.id.rbPolish;
            case LanguageManager.LANG_CZECH:
                return R.id.rbCzech;
            case LanguageManager.LANG_HEBREW:
                return R.id.rbHebrew;
            case LanguageManager.LANG_ENGLISH:
            default:
                return R.id.rbEnglish;
        }
    }

    @NonNull
    private String getLanguageForRadioButtonId(@IdRes int checkedId) {
        if (checkedId == R.id.rbRussian) {
            return LanguageManager.LANG_RUSSIAN;
        } else if (checkedId == R.id.rbUkrainian) {
            return LanguageManager.LANG_UKRAINIAN;
        } else if (checkedId == R.id.rbPolish) {
            return LanguageManager.LANG_POLISH;
        } else if (checkedId == R.id.rbCzech) {
            return LanguageManager.LANG_CZECH;
        } else if (checkedId == R.id.rbHebrew) {
            return LanguageManager.LANG_HEBREW;
        } else {
            return LanguageManager.LANG_ENGLISH;
        }
    }
}
