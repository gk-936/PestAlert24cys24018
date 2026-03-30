package com.pestalert.ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.pestalert.R;
import com.pestalert.databinding.FragmentReportStep1Binding;

public class Step1Fragment extends Fragment {
    private FragmentReportStep1Binding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentReportStep1Binding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    public String getCrop() { return binding.etCrop.getText().toString(); }
    public String getPest() { return binding.etPest.getText().toString(); }
    public int getSeverity() {
        int id = binding.rgSeverity.getCheckedRadioButtonId();
        if (id == R.id.rb_1) return 1;
        if (id == R.id.rb_2) return 2;
        if (id == R.id.rb_3) return 3;
        if (id == R.id.rb_4) return 4;
        if (id == R.id.rb_5) return 5;
        return 1;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}