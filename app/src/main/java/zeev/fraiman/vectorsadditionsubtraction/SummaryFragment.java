package zeev.fraiman.vectorsadditionsubtraction;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.materialswitch.MaterialSwitch;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SummaryFragment extends Fragment {

    private VectorDrawingView vectorView;
    private float x1, y1, x2, y2;
    private DatabaseHelper db;
    private LinearLayout loadingLayout;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_summary, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        vectorView = view.findViewById(R.id.vectorView);
        MaterialButton btnSave = view.findViewById(R.id.btnSave);
        MaterialButton btnRestart = view.findViewById(R.id.btnRestart);
        MaterialButton btnHistory = view.findViewById(R.id.btnHistory);
        loadingLayout = view.findViewById(R.id.loadingLayout);
        db = new DatabaseHelper(getContext());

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

        vectorView.setIsSubtraction(false);
        vectorView.setVectors(x1, y1, x2, y2);
        vectorView.setResult(x1 + x2, y1 + y2);
        vectorView.setResult2(x1 - x2, y1 - y2);
        vectorView.post(() -> vectorView.autoScale());

        btnSave.setOnClickListener(v -> {
            loadingLayout.setVisibility(View.VISIBLE);
            executor.execute(() -> {
                float sumX = x1 + x2;
                float sumY = y1 + y2;
                double sumLen = Math.sqrt(sumX * sumX + sumY * sumY);
                db.insertRecord(x1, y1, x2, y2, "Addition", sumX, sumY, sumLen);

                float diffX = x1 - x2;
                float diffY = y1 - y2;
                double diffLen = Math.sqrt(diffX * diffX + diffY * diffY);
                db.insertRecord(x1, y1, x2, y2, "Subtraction", diffX, diffY, diffLen);

                if (getActivity() != null) {
                    getActivity().runOnUiThread(() -> {
                        loadingLayout.setVisibility(View.GONE);
                        Toast.makeText(getContext(), R.string.msg_records_saved, Toast.LENGTH_SHORT).show();
                        btnSave.setEnabled(false);
                    });
                }
            });
        });

        btnRestart.setOnClickListener(v -> Navigation.findNavController(view).navigate(R.id.action_summary_to_drawing));

        btnHistory.setOnClickListener(v -> Navigation.findNavController(view).navigate(R.id.action_summary_to_history));
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}
