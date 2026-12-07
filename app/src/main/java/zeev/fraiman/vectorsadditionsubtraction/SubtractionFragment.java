package zeev.fraiman.vectorsadditionsubtraction;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.materialswitch.MaterialSwitch;

public class SubtractionFragment extends Fragment {

    private VectorDrawingView vectorView;
    private float x1, y1, x2, y2;
    private boolean snapToGrid = false;
    private boolean initializedFromArgs = false;
    private boolean formulaRevealed = false;
    private boolean animationCancelled = false;

    private View formulaContainer;
    private TextView tvResult;
    private TextView tvPolarInfo;
    private MaterialButton btnNext;
    @Nullable
    private ValueAnimator animator;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_subtraction, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        vectorView = view.findViewById(R.id.vectorView);
        formulaContainer = view.findViewById(R.id.formulaContainer);
        tvResult = view.findViewById(R.id.tvResult);
        tvPolarInfo = view.findViewById(R.id.tvPolarInfo);
        btnNext = view.findViewById(R.id.btnNext);
        MaterialButton btnAnalytics = view.findViewById(R.id.btnAnalytics);
        btnAnalytics.setOnClickListener(v -> VectorAnalyticsSheet.show(requireContext(), x1, y1, x2, y2));

        MaterialSwitch swProjections = view.findViewById(R.id.swProjections);
        MaterialSwitch swConstruction = view.findViewById(R.id.swConstruction);
        MaterialSwitch swSnapToGrid = view.findViewById(R.id.swSnapToGrid);

        if (!initializedFromArgs && getArguments() != null) {
            x1 = getArguments().getFloat("x1");
            y1 = getArguments().getFloat("y1");
            x2 = getArguments().getFloat("x2");
            y2 = getArguments().getFloat("y2");
            snapToGrid = getArguments().getBoolean("snapToGrid", false);
            initializedFromArgs = true;
        }

        swSnapToGrid.setChecked(snapToGrid);
        vectorView.setSnapToGrid(snapToGrid);

        swProjections.setOnCheckedChangeListener((btn, isChecked) -> vectorView.setShowProjections(isChecked));
        swConstruction.setOnCheckedChangeListener((btn, isChecked) -> vectorView.setShowConstruction(isChecked));
        swSnapToGrid.setOnCheckedChangeListener((btn, isChecked) -> {
            snapToGrid = isChecked;
            vectorView.setSnapToGrid(isChecked);
        });

        vectorView.setIsSubtraction(true);
        vectorView.setVectors(x1, y1, x2, y2);
        updateSubtractionResult();
        vectorView.setEndpointDraggingEnabled(true);
        vectorView.post(() -> vectorView.autoScale());

        vectorView.setOnVectorsChangedListener((nx1, ny1, nx2, ny2) -> {
            if (animator != null && animator.isRunning()) {
                animator.cancel();
            }
            x1 = nx1;
            y1 = ny1;
            x2 = nx2;
            y2 = ny2;
            updateSubtractionResult();
            revealResult(false);
        });

        formulaRevealed = false;
        animationCancelled = false;

        animator = ValueAnimator.ofFloat(0f, 1f);
        animator.setDuration(6000);
        animator.addUpdateListener(animation -> {
            float progress = (float) animation.getAnimatedValue();
            vectorView.setAnimationProgress(progress);
        });
        animator.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationCancel(Animator animation) {
                animationCancelled = true;
            }

            @Override
            public void onAnimationEnd(Animator animation) {
                if (!isAdded() || animationCancelled) return;
                revealResult(true);
            }
        });
        animator.start();

        btnNext.setOnClickListener(v -> {
            Bundle args = new Bundle();
            args.putFloat("x1", x1);
            args.putFloat("y1", y1);
            args.putFloat("x2", x2);
            args.putFloat("y2", y2);
            args.putBoolean("snapToGrid", snapToGrid);
            Navigation.findNavController(view).navigate(R.id.action_subtraction_to_summary, args);
        });
    }

    private void updateSubtractionResult() {
        float rx = x1 - x2;
        float ry = y1 - y2;
        double length = VectorMath.magnitude(rx, ry);
        double resAngleDeg = VectorMath.polarAngleDegrees(rx, ry);
        double resAngleRad = VectorMath.polarAngleRadians(rx, ry);
        double angleBetween = VectorMath.angleBetweenDegrees(x1, y1, x2, y2);
        vectorView.setResult(rx, ry);
        if (isAdded()) {
            tvResult.setText(getString(R.string.result_subtraction_format,
                    x1, x2, y1, y2, rx, ry, length));
            tvPolarInfo.setText(getString(R.string.polar_result_line,
                    resAngleDeg, resAngleRad, angleBetween));
        }
    }

    private void revealResult(boolean animate) {
        if (!isAdded()) return;
        vectorView.setAnimationProgress(1.0f);
        if (!formulaRevealed) {
            formulaRevealed = true;
            formulaContainer.setVisibility(View.VISIBLE);
            if (animate) {
                formulaContainer.setAlpha(0f);
                formulaContainer.animate().alpha(1f).setDuration(350L).start();
            } else {
                formulaContainer.setAlpha(1f);
            }
            btnNext.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void onDestroyView() {
        if (animator != null) {
            animator.cancel();
            animator = null;
        }
        super.onDestroyView();
    }
}
