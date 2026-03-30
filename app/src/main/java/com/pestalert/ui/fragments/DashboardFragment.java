package com.pestalert.ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.pestalert.data.DatabaseHelper;
import com.pestalert.databinding.FragmentDashboardBinding;
import com.pestalert.model.PestReport;
import com.pestalert.ui.adapters.ReportAdapter;
import java.util.List;

public class DashboardFragment extends Fragment {
    private FragmentDashboardBinding binding;
    private DatabaseHelper dbHelper;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentDashboardBinding.inflate(inflater, container, false);
        dbHelper = new DatabaseHelper(requireContext());
        
        setupRecyclerView();
        
        return binding.getRoot();
    }

    @Override
    public void onResume() {
        super.onResume();
        refreshReports();
    }

    private void setupRecyclerView() {
        binding.rvReports.setLayoutManager(new LinearLayoutManager(requireContext()));
        refreshReports();
    }

    private void refreshReports() {
        List<PestReport> reports = dbHelper.getAllReports();
        ReportAdapter adapter = new ReportAdapter(reports);
        binding.rvReports.setAdapter(adapter);
        
        binding.tvAlertsCount.setText(String.valueOf(reports.size()));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}