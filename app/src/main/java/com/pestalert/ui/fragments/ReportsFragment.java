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
import com.pestalert.databinding.FragmentReportsBinding;
import com.pestalert.model.PestReport;
import com.pestalert.ui.adapters.ReportAdapter;
import java.util.List;

public class ReportsFragment extends Fragment {
    private FragmentReportsBinding binding;
    private DatabaseHelper dbHelper;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentReportsBinding.inflate(inflater, container, false);
        dbHelper = new DatabaseHelper(requireContext());
        
        binding.rvAllReports.setLayoutManager(new LinearLayoutManager(requireContext()));
        refreshReports();
        
        return binding.getRoot();
    }

    @Override
    public void onResume() {
        super.onResume();
        refreshReports();
    }

    private void refreshReports() {
        List<PestReport> reports = dbHelper.getAllReports();
        ReportAdapter adapter = new ReportAdapter(reports);
        binding.rvAllReports.setAdapter(adapter);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}