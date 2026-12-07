package zeev.fraiman.vectorsadditionsubtraction;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.snackbar.Snackbar;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class HistoryFragment extends Fragment {

    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private DatabaseHelper db;
    private HistoryAdapter adapter;

    private RecyclerView rvHistory;
    private TextView tvEmpty;
    private TextView tvRecordCount;
    private TextView tvHistoryHint;
    private ProgressBar progressBar;
    private MaterialButton btnExportCsv;
    private MaterialButton btnClearAll;

    @Nullable
    private String currentFilter = null;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_history, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        db = new DatabaseHelper(requireContext());
        rvHistory = view.findViewById(R.id.rvHistory);
        tvEmpty = view.findViewById(R.id.tvEmpty);
        tvRecordCount = view.findViewById(R.id.tvRecordCount);
        tvHistoryHint = view.findViewById(R.id.tvHistoryHint);
        progressBar = view.findViewById(R.id.progressBar);
        btnExportCsv = view.findViewById(R.id.btnExportCsv);
        btnClearAll = view.findViewById(R.id.btnClearAll);
        ChipGroup chipGroupFilter = view.findViewById(R.id.chipGroupFilter);

        adapter = new HistoryAdapter(Collections.emptyList(), new HistoryAdapter.OnRecordActionListener() {
            @Override
            public void onOpenRecord(@NonNull VectorRecord record) {
                Bundle args = new Bundle();
                args.putFloat("x1", record.getX1());
                args.putFloat("y1", record.getY1());
                args.putFloat("x2", record.getX2());
                args.putFloat("y2", record.getY2());
                Navigation.findNavController(view).navigate(R.id.action_history_to_summary, args);
            }

            @Override
            public void onShareRecord(@NonNull VectorRecord record) {
                VectorShareHelper.shareRecordText(requireContext(), record);
            }

            @Override
            public void onDeleteRecord(@NonNull VectorRecord record, int position) {
                deleteRecordWithUndo(view, record, position);
            }
        });

        rvHistory.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvHistory.setAdapter(adapter);

        ItemTouchHelper.SimpleCallback swipeCallback = new ItemTouchHelper.SimpleCallback(
                0, ItemTouchHelper.LEFT | ItemTouchHelper.RIGHT) {
            @Override
            public boolean onMove(
                    @NonNull RecyclerView recyclerView,
                    @NonNull RecyclerView.ViewHolder viewHolder,
                    @NonNull RecyclerView.ViewHolder target
            ) {
                return false;
            }

            @Override
            public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                int pos = viewHolder.getBindingAdapterPosition();
                if (pos != RecyclerView.NO_POSITION) {
                    VectorRecord record = adapter.getRecordAt(pos);
                    deleteRecordWithUndo(view, record, pos);
                }
            }
        };
        new ItemTouchHelper(swipeCallback).attachToRecyclerView(rvHistory);

        chipGroupFilter.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.isEmpty()) return;
            int id = checkedIds.get(0);
            if (id == R.id.chipAddition) {
                currentFilter = "Addition";
            } else if (id == R.id.chipSubtraction) {
                currentFilter = "Subtraction";
            } else {
                currentFilter = null;
            }
            loadRecords();
        });

        btnExportCsv.setOnClickListener(v ->
                VectorShareHelper.exportHistoryCsv(requireContext(), adapter.getRecords()));

        btnClearAll.setOnClickListener(v -> confirmClearAll());

        loadRecords();
    }

    private void loadRecords() {
        progressBar.setVisibility(View.VISIBLE);
        final String filter = currentFilter;
        executor.execute(() -> {
            List<VectorRecord> records = db.getRecordsByOperation(filter);
            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    if (!isAdded()) return;
                    progressBar.setVisibility(View.GONE);
                    adapter.setRecords(records);
                    updateEmptyAndCountState();
                });
            }
        });
    }

    private void deleteRecordWithUndo(@NonNull View anchorView, @NonNull VectorRecord record, int position) {
        adapter.removeAt(position);
        updateEmptyAndCountState();

        executor.execute(() -> db.deleteRecord(record.getId()));

        Snackbar.make(anchorView, R.string.msg_record_deleted, Snackbar.LENGTH_LONG)
                .setAction(R.string.btn_undo, v -> {
                    executor.execute(() -> {
                        db.restoreRecord(record);
                        if (getActivity() != null) {
                            getActivity().runOnUiThread(() -> {
                                if (!isAdded()) return;
                                adapter.insertAt(position, record);
                                rvHistory.scrollToPosition(position);
                                updateEmptyAndCountState();
                            });
                        }
                    });
                })
                .show();
    }

    private void confirmClearAll() {
        new MaterialAlertDialogBuilder(requireContext())
                .setTitle(R.string.dialog_clear_history_title)
                .setMessage(R.string.dialog_clear_history_message)
                .setNegativeButton(R.string.btn_cancel, null)
                .setPositiveButton(R.string.btn_clear_all, (dialog, which) -> {
                    executor.execute(() -> {
                        db.clearAllRecords();
                        if (getActivity() != null) {
                            getActivity().runOnUiThread(() -> {
                                if (!isAdded()) return;
                                adapter.setRecords(Collections.emptyList());
                                updateEmptyAndCountState();
                                Toast.makeText(getContext(), R.string.msg_history_cleared, Toast.LENGTH_SHORT).show();
                            });
                        }
                    });
                })
                .show();
    }

    private void updateEmptyAndCountState() {
        int count = adapter.getItemCount();
        boolean hasItems = count > 0;
        tvEmpty.setVisibility(hasItems ? View.GONE : View.VISIBLE);
        rvHistory.setVisibility(hasItems ? View.VISIBLE : View.GONE);
        tvHistoryHint.setVisibility(hasItems ? View.VISIBLE : View.GONE);
        tvRecordCount.setVisibility(hasItems ? View.VISIBLE : View.GONE);
        if (hasItems) {
            tvRecordCount.setText(getString(R.string.history_count_format, count));
        }
        btnExportCsv.setEnabled(hasItems);
        btnClearAll.setEnabled(hasItems);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}
