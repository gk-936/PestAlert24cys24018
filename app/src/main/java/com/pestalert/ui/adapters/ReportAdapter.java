package com.pestalert.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.pestalert.R;
import com.pestalert.databinding.ItemReportBinding;
import com.pestalert.model.PestReport;
import java.util.List;

public class ReportAdapter extends RecyclerView.Adapter<ReportAdapter.ReportViewHolder> {

    private List<PestReport> reports;

    public ReportAdapter(List<PestReport> reports) {
        this.reports = reports;
    }

    @NonNull
    @Override
    public ReportViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemReportBinding binding = ItemReportBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new ReportViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ReportViewHolder holder, int position) {
        PestReport report = reports.get(position);
        holder.bind(report);
    }

    @Override
    public int getItemCount() {
        return reports.size();
    }

    class ReportViewHolder extends RecyclerView.ViewHolder {
        private ItemReportBinding binding;

        public ReportViewHolder(ItemReportBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(PestReport report) {
            binding.tvCropName.setText(report.getCrop());
            binding.tvPestName.setText(report.getPest());
            binding.tvLocality.setText(report.getLocality());
            
            // Innovation Twist: Dynamic Intensity Bar
            binding.getRoot().post(() -> {
                int parentWidth = binding.intensityBg.getWidth();
                float severityRatio = report.getSeverity() / 5.0f;
                ViewGroup.LayoutParams params = binding.intensityBar.getLayoutParams();
                params.width = (int) (parentWidth * severityRatio);
                binding.intensityBar.setLayoutParams(params);
                
                // Color Logic
                int color;
                if (report.getSeverity() <= 2) {
                    color = ContextCompat.getColor(itemView.getContext(), R.color.stable);
                } else if (report.getSeverity() == 3) {
                    color = ContextCompat.getColor(itemView.getContext(), R.color.warning);
                } else {
                    color = ContextCompat.getColor(itemView.getContext(), R.color.critical);
                }
                binding.intensityBar.setBackgroundColor(color);
            });
            
            // Image loading would happen here (e.g., using Glide or Bitmap factory)
            // binding.ivPest.setImageURI(Uri.parse(report.getImagePath()));
        }
    }
}