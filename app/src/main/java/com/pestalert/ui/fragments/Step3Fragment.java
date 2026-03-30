package com.pestalert.ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.pestalert.databinding.FragmentReportStep3Binding;

public class Step3Fragment extends Fragment {
    private FragmentReportStep3Binding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentReportStep3Binding.inflate(inflater, container, false);
        
        binding.btnRefreshLocation.setOnClickListener(v -> {
            if (getActivity() instanceof CreateReportActivity) {
                ((CreateReportActivity) getActivity()).fetchLocation();
            }
        });
        
        return binding.getRoot();
    }

    public void setLocationData(double lat, double lng, String locality) {
        if (binding != null) {
            binding.tvLatLng.setText(String.format(java.util.Locale.US, "%.4f° N, %.4f° E", lat, lng));
            binding.tvLocalityName.setText(locality);
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}