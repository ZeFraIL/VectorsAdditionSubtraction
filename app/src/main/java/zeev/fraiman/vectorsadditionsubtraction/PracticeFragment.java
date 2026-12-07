package zeev.fraiman.vectorsadditionsubtraction;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Locale;

public class PracticeFragment extends Fragment {

    private static final String PREFS_NAME = "practice_stats";
    private static final String KEY_BEST_STREAK = "best_streak";
    private static final float ANSWER_TOLERANCE = 0.45f;

    private final PracticeEngine engine = new PracticeEngine();
    private PracticeEngine.Difficulty currentDifficulty = PracticeEngine.Difficulty.EASY;
    private PracticeEngine.PracticeTask currentTask;

    private VectorDrawingView vectorView;
    private TextView tvScore;
    private TextView tvStreak;
    private TextView tvPrompt;
    private TextView tvGivenVectors;
    private MaterialCardView feedbackCard;
    private TextView tvFeedback;
    private TextInputEditText etAnswerX;
    private TextInputEditText etAnswerY;
    private MaterialButton btnHint;
    private MaterialButton btnAction;

    private float userAnswerX = 0f;
    private float userAnswerY = 0f;
    private boolean hasUserAnswer = false;
    private boolean isChecked = false;
    private boolean isSyncingInputs = false;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_practice, container, false);
    }

    @SuppressLint("ClickableViewAccessibility")
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        vectorView = view.findViewById(R.id.vectorView);
        tvScore = view.findViewById(R.id.tvScore);
        tvStreak = view.findViewById(R.id.tvStreak);
        tvPrompt = view.findViewById(R.id.tvPrompt);
        tvGivenVectors = view.findViewById(R.id.tvGivenVectors);
        feedbackCard = view.findViewById(R.id.feedbackCard);
        tvFeedback = view.findViewById(R.id.tvFeedback);
        etAnswerX = view.findViewById(R.id.etAnswerX);
        etAnswerY = view.findViewById(R.id.etAnswerY);
        btnHint = view.findViewById(R.id.btnHint);
        btnAction = view.findViewById(R.id.btnAction);
        ChipGroup chipGroupDifficulty = view.findViewById(R.id.chipGroupDifficulty);

        SharedPreferences prefs = requireContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        engine.setInitialBestStreak(prefs.getInt(KEY_BEST_STREAK, 0));

        vectorView.setShowAngle(false);
        vectorView.setEndpointDraggingEnabled(false);

        // Allow drawing / dragging the candidate answer vector directly on the grid
        vectorView.setOnTouchListener((v, event) -> {
            if (isChecked) {
                return false;
            }
            switch (event.getActionMasked()) {
                case MotionEvent.ACTION_DOWN:
                case MotionEvent.ACTION_MOVE:
                case MotionEvent.ACTION_UP:
                    // Snap to nearest integer coordinate so exact answers are easy at any zoom level
                    float mathX = Math.round(vectorView.screenToMathX(event.getX()));
                    float mathY = Math.round(vectorView.screenToMathY(event.getY()));
                    if (Math.abs(mathX) < 1e-4f) mathX = 0f;
                    if (Math.abs(mathY) < 1e-4f) mathY = 0f;

                    userAnswerX = mathX;
                    userAnswerY = mathY;
                    hasUserAnswer = true;
                    vectorView.setUserAnswer(userAnswerX, userAnswerY, null);
                    syncInputsFromCanvas();
                    return true;
                default:
                    return false;
            }
        });

        TextWatcher answerWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                if (isSyncingInputs || isChecked) {
                    return;
                }
                Float px = parseNumber(etAnswerX);
                Float py = parseNumber(etAnswerY);
                if (px != null && py != null) {
                    userAnswerX = px;
                    userAnswerY = py;
                    hasUserAnswer = true;
                    vectorView.setUserAnswer(userAnswerX, userAnswerY, null);
                } else {
                    hasUserAnswer = false;
                    vectorView.clearUserAnswer();
                }
            }
        };
        etAnswerX.addTextChangedListener(answerWatcher);
        etAnswerY.addTextChangedListener(answerWatcher);

        chipGroupDifficulty.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.isEmpty()) return;
            int id = checkedIds.get(0);
            if (id == R.id.chipMedium) {
                currentDifficulty = PracticeEngine.Difficulty.MEDIUM;
            } else if (id == R.id.chipHard) {
                currentDifficulty = PracticeEngine.Difficulty.HARD;
            } else {
                currentDifficulty = PracticeEngine.Difficulty.EASY;
            }
            startNewTask();
        });

        btnHint.setOnClickListener(v -> {
            if (currentTask == null || isChecked) return;
            vectorView.setPracticeHint(currentTask.getOperation());
            showFeedbackBanner(
                    getString(R.string.hint_construction_shown),
                    R.color.edtech_tertiary_container,
                    R.color.edtech_on_tertiary_container
            );
            btnHint.setEnabled(false);
        });

        btnAction.setOnClickListener(v -> {
            if (isChecked) {
                startNewTask();
            } else {
                checkUserAnswer();
            }
        });

        updateStatsHeader();
        startNewTask();
    }

    private void startNewTask() {
        currentTask = engine.generateTask(currentDifficulty);
        isChecked = false;
        hasUserAnswer = false;
        userAnswerX = 0f;
        userAnswerY = 0f;

        tvPrompt.setText(getString(R.string.practice_prompt_format, currentTask.getOperationExpression()));
        tvGivenVectors.setText(getString(R.string.practice_given_format,
                currentTask.getX1(), currentTask.getY1(),
                currentTask.getX2(), currentTask.getY2()));

        feedbackCard.setVisibility(View.GONE);
        btnHint.setEnabled(true);
        etAnswerX.setEnabled(true);
        etAnswerY.setEnabled(true);

        isSyncingInputs = true;
        etAnswerX.setText("");
        etAnswerY.setText("");
        isSyncingInputs = false;

        btnAction.setText(R.string.btn_check_answer);
        btnAction.setIconResource(R.drawable.ic_check);

        vectorView.clearResult();
        vectorView.clearUserAnswer();
        vectorView.setPracticeHint(null);
        vectorView.setShowConstruction(false);
        vectorView.setIsSubtraction(currentTask.getOperation() != PracticeEngine.Operation.ADDITION);
        vectorView.setVectors(
                currentTask.getX1(), currentTask.getY1(),
                currentTask.getX2(), currentTask.getY2()
        );
        vectorView.post(vectorView::autoScale);
    }

    private void checkUserAnswer() {
        if (currentTask == null) return;

        Float typedX = parseNumber(etAnswerX);
        Float typedY = parseNumber(etAnswerY);
        if (typedX != null && typedY != null) {
            userAnswerX = typedX;
            userAnswerY = typedY;
            hasUserAnswer = true;
        }

        if (!hasUserAnswer) {
            Toast.makeText(requireContext(), R.string.err_no_answer_yet, Toast.LENGTH_SHORT).show();
            return;
        }

        isChecked = true;
        etAnswerX.setEnabled(false);
        etAnswerY.setEnabled(false);
        btnHint.setEnabled(false);

        boolean correct = engine.isAnswerCorrect(currentTask, userAnswerX, userAnswerY, ANSWER_TOLERANCE);
        engine.recordAttempt(correct);

        SharedPreferences prefs = requireContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        prefs.edit().putInt(KEY_BEST_STREAK, engine.getBestStreak()).apply();

        vectorView.setPracticeHint(currentTask.getOperation());
        vectorView.setAnimationProgress(1.0f);
        vectorView.setResult(currentTask.getExpectedX(), currentTask.getExpectedY());

        if (correct) {
            vectorView.clearUserAnswer();
            showFeedbackBanner(
                    getString(R.string.practice_feedback_correct,
                            currentTask.getOperationExpression(),
                            currentTask.getExpectedX(), currentTask.getExpectedY()),
                    R.color.vector_sum_tint,
                    R.color.vector_sum_color
            );
        } else {
            vectorView.setUserAnswer(userAnswerX, userAnswerY, false);
            showFeedbackBanner(
                    getString(R.string.practice_feedback_wrong,
                            userAnswerX, userAnswerY,
                            currentTask.getExpectedX(), currentTask.getExpectedY()),
                    R.color.vector_diff_tint,
                    R.color.vector_diff_color
            );
        }
        vectorView.autoScale();

        btnAction.setText(R.string.btn_next_task);
        btnAction.setIconResource(R.drawable.ic_arrow_forward);
        updateStatsHeader();
    }

    private void syncInputsFromCanvas() {
        isSyncingInputs = true;
        etAnswerX.setText(formatCoord(userAnswerX));
        etAnswerY.setText(formatCoord(userAnswerY));
        isSyncingInputs = false;
    }

    private void showFeedbackBanner(@NonNull String message, int bgColorRes, int textColorRes) {
        feedbackCard.setCardBackgroundColor(ContextCompat.getColor(requireContext(), bgColorRes));
        tvFeedback.setTextColor(ContextCompat.getColor(requireContext(), textColorRes));
        tvFeedback.setText(message);
        feedbackCard.setVisibility(View.VISIBLE);
    }

    private void updateStatsHeader() {
        tvScore.setText(getString(R.string.practice_score_format,
                engine.getSolvedCount(), engine.getAttemptCount()));
        tvStreak.setText(getString(R.string.practice_streak_format,
                engine.getCurrentStreak(), engine.getBestStreak()));
    }

    @Nullable
    private Float parseNumber(@NonNull TextInputEditText editText) {
        CharSequence text = editText.getText();
        if (text == null) return null;
        String normalized = text.toString().trim().replace(',', '.');
        if (TextUtils.isEmpty(normalized)) return null;
        try {
            float val = Float.parseFloat(normalized);
            return (Float.isNaN(val) || Float.isInfinite(val)) ? null : val;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private String formatCoord(float value) {
        if (Math.abs(value - Math.round(value)) < 0.005f) {
            return String.valueOf(Math.round(value));
        }
        return String.format(Locale.US, "%.1f", value);
    }
}
