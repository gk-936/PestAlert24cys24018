package com.pestalert.ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.pestalert.data.DatabaseHelper;
import com.pestalert.databinding.ActivityReportDetailBinding;
import com.pestalert.model.PestReport;
import java.util.List;

public class ReportDetailActivity extends AppCompatActivity {

    private ActivityReportDetailBinding binding;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityReportDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        dbHelper = new DatabaseHelper(this);
        int reportId = getIntent().getIntExtra("report_id", -1);

        if (reportId != -1) {
            loadReportDetails(reportId);
        }

        binding.toolbar.setNavigationOnClickListener(v -> finish());
    }

    private void loadReportDetails(int reportId) {
        List<PestReport> reports = dbHelper.getAllReports();
        PestReport report = null;
        for (PestReport r : reports) {
            if (r.getId() == reportId) {
                report = r;
                break;
            }
        }

        if (report != null) {
            binding.tvDetailPest.setText(report.getPest());
            binding.tvDetailCrop.setText(report.getCrop() + " • " + report.getLocality());
            binding.tvDetailSeverity.setText("Severity Level: " + report.getSeverity());
            binding.tvDetailLocation.setText(
                String.format("%.4f° N, %.4f° E\n%s", 
                report.getLatitude(), 
                report.getLongitude(), 
                report.getLocality()));
        }
    }
}
