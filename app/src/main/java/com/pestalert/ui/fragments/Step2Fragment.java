package com.pestalert.ui.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.pestalert.databinding.FragmentReportStep2Binding;

public class Step2Fragment extends Fragment {
    private FragmentReportStep2Binding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentReportStep2Binding.inflate(inflater, container, false);
        
        binding.fabCapture.setOnClickListener(v -> {
            Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            if (takePictureIntent.resolveActivity(requireActivity().getPackageManager()) != null) {
                requireActivity().startActivityForResult(takePictureIntent, 1001);
            }
        });
        
        return binding.getRoot();
    }

    public void setPreviewImage(android.graphics.Bitmap bitmap) {
        binding.ivPreview.setImageBitmap(bitmap);
        binding.layoutCapture.setVisibility(View.GONE);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}