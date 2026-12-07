package zeev.fraiman.vectorsadditionsubtraction;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.ViewHolder> {

    public interface OnRecordActionListener {
        void onOpenRecord(@NonNull VectorRecord record);
        void onShareRecord(@NonNull VectorRecord record);
        void onDeleteRecord(@NonNull VectorRecord record, int position);
    }

    private final List<VectorRecord> records = new ArrayList<>();
    @NonNull
    private final OnRecordActionListener listener;

    public HistoryAdapter(@NonNull List<VectorRecord> initialRecords, @NonNull OnRecordActionListener listener) {
        this.records.addAll(initialRecords);
        this.listener = listener;
    }

    public void setRecords(@NonNull List<VectorRecord> newRecords) {
        records.clear();
        records.addAll(newRecords);
        notifyDataSetChanged();
    }

    @NonNull
    public List<VectorRecord> getRecords() {
        return new ArrayList<>(records);
    }

    @NonNull
    public VectorRecord getRecordAt(int position) {
        return records.get(position);
    }

    public void removeAt(int position) {
        if (position >= 0 && position < records.size()) {
            records.remove(position);
            notifyItemRemoved(position);
        }
    }

    public void insertAt(int position, @NonNull VectorRecord record) {
        int safePos = Math.max(0, Math.min(position, records.size()));
        records.add(safePos, record);
        notifyItemInserted(safePos);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_vector_record, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        VectorRecord record = records.get(position);
        Context context = holder.itemView.getContext();

        boolean isSubtraction = "Subtraction".equalsIgnoreCase(record.getOperation());
        if (isSubtraction) {
            holder.tvOperation.setText(R.string.title_vector_subtraction);
            holder.tvOperationBadge.setText("−");
            holder.tvOperationBadge.setTextColor(ContextCompat.getColor(context, R.color.vector_diff_color));
            holder.tvOperationBadge.setBackgroundTintList(
                    ColorStateList.valueOf(ContextCompat.getColor(context, R.color.vector_diff_tint)));
        } else {
            holder.tvOperation.setText(R.string.title_vector_addition);
            holder.tvOperationBadge.setText("+");
            holder.tvOperationBadge.setTextColor(ContextCompat.getColor(context, R.color.vector_sum_color));
            holder.tvOperationBadge.setBackgroundTintList(
                    ColorStateList.valueOf(ContextCompat.getColor(context, R.color.vector_sum_tint)));
        }

        holder.tvVectors.setText(context.getString(R.string.history_v1_v2,
                record.getX1(), record.getY1(), record.getX2(), record.getY2()));
        holder.tvResult.setText(context.getString(R.string.history_result,
                record.getResultX(), record.getResultY()));
        holder.tvLength.setText(context.getString(R.string.history_length, record.getLength()));

        double angleDeg = VectorMath.angleBetweenDegrees(
                record.getX1(), record.getY1(), record.getX2(), record.getY2());
        double dot = VectorMath.dotProduct(
                record.getX1(), record.getY1(), record.getX2(), record.getY2());
        holder.tvMetrics.setText(context.getString(R.string.analytics_chip_summary, angleDeg, dot));

        holder.itemView.setOnClickListener(v -> listener.onOpenRecord(record));
        holder.btnShareRecord.setOnClickListener(v -> listener.onShareRecord(record));
        holder.btnDeleteRecord.setOnClickListener(v -> {
            int pos = holder.getBindingAdapterPosition();
            if (pos != RecyclerView.NO_POSITION) {
                listener.onDeleteRecord(records.get(pos), pos);
            }
        });
    }

    @Override
    public int getItemCount() {
        return records.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        final TextView tvOperationBadge;
        final TextView tvOperation;
        final TextView tvVectors;
        final TextView tvResult;
        final TextView tvLength;
        final TextView tvMetrics;
        final ImageButton btnShareRecord;
        final ImageButton btnDeleteRecord;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvOperationBadge = itemView.findViewById(R.id.tvOperationBadge);
            tvOperation = itemView.findViewById(R.id.tvOperation);
            tvVectors = itemView.findViewById(R.id.tvVectors);
            tvResult = itemView.findViewById(R.id.tvResult);
            tvLength = itemView.findViewById(R.id.tvLength);
            tvMetrics = itemView.findViewById(R.id.tvMetrics);
            btnShareRecord = itemView.findViewById(R.id.btnShareRecord);
            btnDeleteRecord = itemView.findViewById(R.id.btnDeleteRecord);
        }
    }
}
