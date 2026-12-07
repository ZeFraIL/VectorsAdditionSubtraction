package zeev.fraiman.vectorsadditionsubtraction;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Locale;

public class DrawingFragment extends Fragment {

    private static final float MIN_VECTOR_LEN = 0.001f;

    private VectorDrawingView vectorView;
    private float x1, y1, x2, y2;
    private int vectorsDrawn = 0;
    private boolean snapToGridEnabled = false;
    private MaterialButton btnNext;
    private MaterialButton btnReset;
    private MaterialSwitch swSnapToGrid;
    private TextView instruction;
    private TextView tvDragHint;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_drawing, container, false);
    }

    @SuppressLint("ClickableViewAccessibility")
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        vectorView = view.findViewById(R.id.vectorView);
        btnNext = view.findViewById(R.id.btnNext);
        btnReset = view.findViewById(R.id.btnReset);
        MaterialButton btnManualInput = view.findViewById(R.id.btnManualInput);
        swSnapToGrid = view.findViewById(R.id.swSnapToGrid);
        instruction = view.findViewById(R.id.instruction);
        tvDragHint = view.findViewById(R.id.tvDragHint);

        swSnapToGrid.setChecked(snapToGridEnabled);
        vectorView.setSnapToGrid(snapToGridEnabled);
        swSnapToGrid.setOnCheckedChangeListener((buttonView, isChecked) -> {
            snapToGridEnabled = isChecked;
            vectorView.setSnapToGrid(isChecked);
        });

        vectorView.setOnVectorsChangedListener((nx1, ny1, nx2, ny2) -> {
            x1 = nx1;
            y1 = ny1;
            x2 = nx2;
            y2 = ny2;
        });

        vectorView.setOnTouchListener((v, event) -> {
            if (vectorsDrawn >= 2) {
                // Delegate to VectorDrawingView for live endpoint fine-tuning
                return false;
            }

            float rawX = vectorView.screenToMathX(event.getX());
            float rawY = vectorView.screenToMathY(event.getY());
            float touchX = vectorView.snapCoordinate(rawX);
            float touchY = vectorView.snapCoordinate(rawY);

            switch (event.getActionMasked()) {
                case MotionEvent.ACTION_DOWN:
                case MotionEvent.ACTION_MOVE:
                    vectorView.setTempVector(rawX, rawY);
                    break;
                case MotionEvent.ACTION_UP:
                    float minLen = Math.max(0.05f, vectorView.getGridStepMath() * 0.2f);
                    if (Math.hypot(touchX, touchY) < minLen) {
                        // Ignore accidental tap at the origin
                        if (vectorsDrawn == 0) {
                            vectorView.setVectors(0f, 0f, 0f, 0f);
                        } else {
                            vectorView.setVectors(x1, y1, 0f, 0f);
                        }
                        break;
                    }
                    if (vectorsDrawn == 0) {
                        x1 = touchX;
                        y1 = touchY;
                        vectorsDrawn = 1;
                        vectorView.setVectors(x1, y1, 0f, 0f);
                        updateUiForDrawingState();
                    } else if (vectorsDrawn == 1) {
                        x2 = touchX;
                        y2 = touchY;
                        vectorsDrawn = 2;
                        vectorView.setVectors(x1, y1, x2, y2);
                        updateUiForDrawingState();
                    }
                    break;
                case MotionEvent.ACTION_CANCEL:
                    if (vectorsDrawn == 0) {
                        vectorView.setVectors(0f, 0f, 0f, 0f);
                    } else {
                        vectorView.setVectors(x1, y1, 0f, 0f);
                    }
                    break;
            }
            return true;
        });

        btnReset.setOnClickListener(v -> resetDrawing());

        btnManualInput.setOnClickListener(v -> showManualCoordinatesDialog());

        btnNext.setOnClickListener(v -> {
            Bundle args = new Bundle();
            args.putFloat("x1", x1);
            args.putFloat("y1", y1);
            args.putFloat("x2", x2);
            args.putFloat("y2", y2);
            args.putBoolean("snapToGrid", swSnapToGrid.isChecked());
            Navigation.findNavController(view).navigate(R.id.action_drawing_to_addition, args);
        });

        if (vectorsDrawn == 1) {
            vectorView.setVectors(x1, y1, 0f, 0f);
        } else if (vectorsDrawn == 2) {
            vectorView.setVectors(x1, y1, x2, y2);
            vectorView.post(() -> vectorView.autoScale());
        }
        updateUiForDrawingState();
    }

    private void resetDrawing() {
        x1 = 0f;
        y1 = 0f;
        x2 = 0f;
        y2 = 0f;
        vectorsDrawn = 0;
        vectorView.setEndpointDraggingEnabled(false);
        vectorView.resetCanvas();
        updateUiForDrawingState();
    }

    private void updateUiForDrawingState() {
        if (vectorsDrawn == 0) {
            instruction.setText(R.string.instr_draw_vectors);
            tvDragHint.setVisibility(View.GONE);
            btnNext.setVisibility(View.GONE);
            btnReset.setEnabled(false);
            vectorView.setEndpointDraggingEnabled(false);
        } else if (vectorsDrawn == 1) {
            instruction.setText(R.string.instr_draw_second);
            tvDragHint.setVisibility(View.GONE);
            btnNext.setVisibility(View.GONE);
            btnReset.setEnabled(true);
            vectorView.setEndpointDraggingEnabled(false);
        } else {
            instruction.setText(R.string.instr_both_drawn);
            tvDragHint.setVisibility(View.VISIBLE);
            btnNext.setVisibility(View.VISIBLE);
            btnReset.setEnabled(true);
            vectorView.setEndpointDraggingEnabled(true);
        }
    }

    private void showManualCoordinatesDialog() {
        View dialogView = LayoutInflater.from(requireContext())
                .inflate(R.layout.dialog_manual_coordinates, null);

        TextInputEditText etX1 = dialogView.findViewById(R.id.etX1);
        TextInputEditText etY1 = dialogView.findViewById(R.id.etY1);
        TextInputEditText etX2 = dialogView.findViewById(R.id.etX2);
        TextInputEditText etY2 = dialogView.findViewById(R.id.etY2);
        TextView tvError = dialogView.findViewById(R.id.tvError);

        if (vectorsDrawn >= 1) {
            etX1.setText(formatEditableCoord(x1));
            etY1.setText(formatEditableCoord(y1));
        }
        if (vectorsDrawn >= 2) {
            etX2.setText(formatEditableCoord(x2));
            etY2.setText(formatEditableCoord(y2));
        }

        AlertDialog dialog = new MaterialAlertDialogBuilder(requireContext())
                .setTitle(R.string.dialog_manual_title)
                .setView(dialogView)
                .setNegativeButton(R.string.btn_cancel, null)
                .setPositiveButton(R.string.btn_apply, null)
                .create();

        dialog.setOnShowListener(d -> {
            Button positiveButton = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
            positiveButton.setOnClickListener(v -> {
                Float px1 = parseCoordinate(etX1);
                Float py1 = parseCoordinate(etY1);
                Float px2 = parseCoordinate(etX2);
                Float py2 = parseCoordinate(etY2);

                if (px1 == null || py1 == null || px2 == null || py2 == null) {
                    tvError.setText(R.string.err_invalid_number);
                    tvError.setVisibility(View.VISIBLE);
                    return;
                }

                if (Math.hypot(px1, py1) < MIN_VECTOR_LEN || Math.hypot(px2, py2) < MIN_VECTOR_LEN) {
                    tvError.setText(R.string.err_zero_vector);
                    tvError.setVisibility(View.VISIBLE);
                    return;
                }

                tvError.setVisibility(View.GONE);
                x1 = px1;
                y1 = py1;
                x2 = px2;
                y2 = py2;
                vectorsDrawn = 2;
                vectorView.setVectors(x1, y1, x2, y2);
                vectorView.autoScale();
                updateUiForDrawingState();
                dialog.dismiss();
            });
        });

        dialog.show();
    }

    @Nullable
    private Float parseCoordinate(@NonNull TextInputEditText editText) {
        CharSequence text = editText.getText();
        if (text == null) {
            return null;
        }
        String normalized = text.toString().trim().replace(',', '.');
        if (TextUtils.isEmpty(normalized)) {
            return null;
        }
        try {
            float value = Float.parseFloat(normalized);
            if (Float.isNaN(value) || Float.isInfinite(value)) {
                return null;
            }
            return value;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private String formatEditableCoord(float value) {
        if (Math.abs(value - Math.round(value)) < 0.005f) {
            return String.valueOf(Math.round(value));
        }
        return String.format(Locale.US, "%.2f", value).replaceAll("0+$", "").replaceAll("\\.$", "");
    }
}
