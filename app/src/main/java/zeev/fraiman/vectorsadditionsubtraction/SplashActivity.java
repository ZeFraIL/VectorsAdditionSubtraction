package zeev.fraiman.vectorsadditionsubtraction;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

@SuppressLint("CustomSplashScreen")
public class SplashActivity extends AppCompatActivity {

    private static final long SPLASH_DURATION_MS = 5000L;
    private static final String KEY_SPLASH_END_TIME = "splash_end_time";

    private final Handler handler = new Handler(Looper.getMainLooper());
    private long splashEndTime;
    private AnimatorSet pulseAnimatorSet;
    private boolean navigated = false;

    private final Runnable navigateRunnable = this::navigateToLanguageSelection;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LanguageManager.applySavedLanguage(this);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.splash_root), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        if (savedInstanceState != null) {
            splashEndTime = savedInstanceState.getLong(KEY_SPLASH_END_TIME,
                    SystemClock.elapsedRealtime() + SPLASH_DURATION_MS);
        } else {
            splashEndTime = SystemClock.elapsedRealtime() + SPLASH_DURATION_MS;
        }

        ImageView ivLogo = findViewById(R.id.ivSplashLogo);
        TextView tvAppName = findViewById(R.id.tvSplashAppName);

        startLogoAnimation(ivLogo, tvAppName);

        long remainingMs = Math.max(0L, splashEndTime - SystemClock.elapsedRealtime());
        handler.postDelayed(navigateRunnable, remainingMs);
    }

    private void startLogoAnimation(@NonNull ImageView ivLogo, @NonNull TextView tvAppName) {
        Animation entranceAnim = AnimationUtils.loadAnimation(this, R.anim.splash_logo_anim);
        entranceAnim.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {
                // No-op
            }

            @Override
            public void onAnimationEnd(Animation animation) {
                if (!isFinishing() && !isDestroyed()) {
                    startPulseAnimation(ivLogo);
                }
            }

            @Override
            public void onAnimationRepeat(Animation animation) {
                // No-op
            }
        });
        ivLogo.startAnimation(entranceAnim);

        tvAppName.animate()
                .alpha(1f)
                .setStartDelay(600L)
                .setDuration(900L)
                .start();
    }

    private void startPulseAnimation(@NonNull ImageView ivLogo) {
        ObjectAnimator scaleX = ObjectAnimator.ofFloat(ivLogo, "scaleX", 1.0f, 1.07f);
        scaleX.setRepeatCount(ValueAnimator.INFINITE);
        scaleX.setRepeatMode(ValueAnimator.REVERSE);

        ObjectAnimator scaleY = ObjectAnimator.ofFloat(ivLogo, "scaleY", 1.0f, 1.07f);
        scaleY.setRepeatCount(ValueAnimator.INFINITE);
        scaleY.setRepeatMode(ValueAnimator.REVERSE);

        pulseAnimatorSet = new AnimatorSet();
        pulseAnimatorSet.playTogether(scaleX, scaleY);
        pulseAnimatorSet.setDuration(900L);
        pulseAnimatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        pulseAnimatorSet.start();
    }

    private void navigateToLanguageSelection() {
        if (navigated || isFinishing() || isDestroyed()) {
            return;
        }
        navigated = true;
        Intent intent = new Intent(this, LanguageActivity.class);
        startActivity(intent);
        finish();
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putLong(KEY_SPLASH_END_TIME, splashEndTime);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(navigateRunnable);
        if (pulseAnimatorSet != null) {
            pulseAnimatorSet.cancel();
        }
    }
}
