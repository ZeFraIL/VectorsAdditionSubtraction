package zeev.fraiman.vectorsadditionsubtraction;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import com.google.android.material.button.MaterialButton;

public class DrawingFragment extends Fragment {

    private VectorDrawingView vectorView;
    private float x1, y1, x2, y2;
    private int vectorsDrawn = 0;
    private MaterialButton btnNext;
    private TextView instruction;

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
        instruction = view.findViewById(R.id.instruction);

        vectorView.setOnTouchListener((v, event) -> {
            float touchX = event.getX() - (v.getWidth() / 2f);
            // Flip Y for mathematical coordinates (positive is UP)
            float touchY = (v.getHeight() / 2f) - event.getY();

            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:
                case MotionEvent.ACTION_MOVE:
                    vectorView.setTempVector(touchX, touchY);
                    break;
                case MotionEvent.ACTION_UP:
                    if (vectorsDrawn == 0) {
                        x1 = touchX;
                        y1 = touchY;
                        vectorsDrawn = 1;
                        instruction.setText(R.string.instr_draw_second);
                        vectorView.setVectors(x1, y1, 0, 0);
                    } else if (vectorsDrawn == 1) {
                        x2 = touchX;
                        y2 = touchY;
                        vectorsDrawn = 2;
                        instruction.setText(R.string.instr_both_drawn);
                        vectorView.setVectors(x1, y1, x2, y2);
                        btnNext.setVisibility(View.VISIBLE);
                    }
                    break;
            }
            return true;
        });

        btnNext.setOnClickListener(v -> {
            Bundle args = new Bundle();
            args.putFloat("x1", x1);
            args.putFloat("y1", y1);
            args.putFloat("x2", x2);
            args.putFloat("y2", y2);
            Navigation.findNavController(view).navigate(R.id.action_drawing_to_addition, args);
        });
    }
}
