package zeev.fraiman.vectorsadditionsubtraction;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.materialswitch.MaterialSwitch;

public class SubtractionFragment extends Fragment {

    private VectorDrawingView vectorView;
    private float x1, y1, x2, y2, rx, ry;
    private LinearLayout formulaContainer;
    private TextView tvResult;
    private MaterialButton btnNext;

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
        btnNext = view.findViewById(R.id.btnNext);

        MaterialSwitch swProjections = view.findViewById(R.id.swProjections);
        MaterialSwitch swConstruction = view.findViewById(R.id.swConstruction);

        swProjections.setOnCheckedChangeListener((btn, isChecked) -> vectorView.setShowProjections(isChecked));
        swConstruction.setOnCheckedChangeListener((btn, isChecked) -> vectorView.setShowConstruction(isChecked));

        if (getArguments() != null) {
            x1 = getArguments().getFloat("x1");
            y1 = getArguments().getFloat("y1");
            x2 = getArguments().getFloat("x2");
            y2 = getArguments().getFloat("y2");
        }

        final float diffX = x1 - x2;
        final float diffY = y1 - y2;
        this.rx = diffX;
        this.ry = diffY;
        double length = Math.sqrt(diffX * diffX + diffY * diffY);

        vectorView.setIsSubtraction(true);
        vectorView.setVectors(x1, y1, x2, y2);
        vectorView.setResult(diffX, diffY);
        vectorView.post(() -> vectorView.autoScale());

        ValueAnimator animator = ValueAnimator.ofFloat(0f, 1f);
        animator.setDuration(6000);
        animator.addUpdateListener(animation -> {
            float progress = (float) animation.getAnimatedValue();
            vectorView.setAnimationProgress(progress);
        });
        animator.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                vectorView.setAnimationProgress(1.0f);
                formulaContainer.setVisibility(View.VISIBLE);
                tvResult.setText(getString(R.string.result_subtraction_format,
                        x1, x2, y1, y2, diffX, diffY, length));
                btnNext.setVisibility(View.VISIBLE);
            }
        });
        animator.start();

        btnNext.setOnClickListener(v -> {
            Bundle args = new Bundle();
            args.putFloat("x1", x1);
            args.putFloat("y1", y1);
            args.putFloat("x2", x2);
            args.putFloat("y2", y2);
            Navigation.findNavController(view).navigate(R.id.action_subtraction_to_summary, args);
        });
    }
}
