package zeev.fraiman.vectorsadditionsubtraction;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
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
    private boolean snapToGrid = false;
    private boolean initializedFromArgs = false;
    private DatabaseHelper db;
    private LinearLayout loadingLayout;
    private TextView tvAnalyticsSummary;
    private TextView tvRelationBadge;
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
        MaterialButton btnShare = view.findViewById(R.id.btnShare);
        MaterialButton btnRestart = view.findViewById(R.id.btnRestart);
        MaterialButton btnHistory = view.findViewById(R.id.btnHistory);
        loadingLayout = view.findViewById(R.id.loadingLayout);
        tvAnalyticsSummary = view.findViewById(R.id.tvAnalyticsSummary);
        tvRelationBadge = view.findViewById(R.id.tvRelationBadge);
        View analyticsStrip = view.findViewById(R.id.analyticsStrip);
        db = new DatabaseHelper(getContext());

        btnShare.setOnClickListener(v ->
                VectorShareHelper.shareCanvasSnapshot(requireContext(), vectorView, x1, y1, x2, y2));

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

        vectorView.setIsSubtraction(false);
        vectorView.setVectors(x1, y1, x2, y2);
        vectorView.setResult(x1 + x2, y1 + y2);
        vectorView.setResult2(x1 - x2, y1 - y2);
        vectorView.setEndpointDraggingEnabled(true);
        vectorView.post(vectorView::autoScale);
        updateLiveAnalyticsStrip();

        analyticsStrip.setOnClickListener(v ->
                VectorAnalyticsSheet.show(requireContext(), x1, y1, x2, y2));

        vectorView.setOnVectorsChangedListener((nx1, ny1, nx2, ny2) -> {
            x1 = nx1;
            y1 = ny1;
            x2 = nx2;
            y2 = ny2;
            vectorView.setResult(x1 + x2, y1 + y2);
            vectorView.setResult2(x1 - x2, y1 - y2);
            updateLiveAnalyticsStrip();
            btnSave.setEnabled(true);
        });

        btnSave.setOnClickListener(v -> {
            loadingLayout.setVisibility(View.VISIBLE);
            final float saveX1 = x1;
            final float saveY1 = y1;
            final float saveX2 = x2;
            final float saveY2 = y2;
            executor.execute(() -> {
                float sumX = saveX1 + saveX2;
                float sumY = saveY1 + saveY2;
                double sumLen = VectorMath.magnitude(sumX, sumY);
                db.insertRecord(saveX1, saveY1, saveX2, saveY2, "Addition", sumX, sumY, sumLen);

                float diffX = saveX1 - saveX2;
                float diffY = saveY1 - saveY2;
                double diffLen = VectorMath.magnitude(diffX, diffY);
                db.insertRecord(saveX1, saveY1, saveX2, saveY2, "Subtraction", diffX, diffY, diffLen);

                if (getActivity() != null) {
                    getActivity().runOnUiThread(() -> {
                        if (!isAdded()) return;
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

    private void updateLiveAnalyticsStrip() {
        if (!isAdded()) return;
        double angleDeg = VectorMath.angleBetweenDegrees(x1, y1, x2, y2);
        double dot = VectorMath.dotProduct(x1, y1, x2, y2);
        VectorMath.Relation relation = VectorMath.classifyRelation(x1, y1, x2, y2);
        tvAnalyticsSummary.setText(getString(R.string.analytics_chip_summary, angleDeg, dot));
        VectorAnalyticsSheet.applyRelationBadge(requireContext(), tvRelationBadge, relation);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}
