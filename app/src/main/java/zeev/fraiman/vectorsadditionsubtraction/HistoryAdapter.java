package zeev.fraiman.vectorsadditionsubtraction;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.Locale;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.ViewHolder> {

    private List<VectorRecord> records;

    public HistoryAdapter(List<VectorRecord> records) {
        this.records = records;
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
        holder.tvOperation.setText(record.getOperation());
        holder.tvVectors.setText(holder.itemView.getContext().getString(R.string.history_v1_v2,
                record.getX1(), record.getY1(), record.getX2(), record.getY2()));
        holder.tvResult.setText(holder.itemView.getContext().getString(R.string.history_result,
                record.getResultX(), record.getResultY()));
        holder.tvLength.setText(holder.itemView.getContext().getString(R.string.history_length, record.getLength()));
    }

    @Override
    public int getItemCount() {
        return records.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvOperation, tvVectors, tvResult, tvLength;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvOperation = itemView.findViewById(R.id.tvOperation);
            tvVectors = itemView.findViewById(R.id.tvVectors);
            tvResult = itemView.findViewById(R.id.tvResult);
            tvLength = itemView.findViewById(R.id.tvLength);
        }
    }
}
