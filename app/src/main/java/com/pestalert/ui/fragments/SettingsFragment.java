package com.pestalert.ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.pestalert.R;
import com.pestalert.databinding.FragmentSettingsBinding;
import com.pestalert.util.LocaleHelper;

public class SettingsFragment extends Fragment {
    private FragmentSettingsBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentSettingsBinding.inflate(inflater, container, false);
        
        // Initial state
        String currentLang = getContext().getSharedPreferences("settings", android.content.Context.MODE_PRIVATE)
                .getString("Locale.Helper.Selected.Language", "en");
        if (currentLang.equals("ta")) {
            binding.rbTamil.setChecked(true);
        } else {
            binding.rbEnglish.setChecked(true);
        }

        binding.rgLanguage.setOnCheckedChangeListener((group, checkedId) -> {
            String lang = (checkedId == R.id.rb_tamil) ? "ta" : "en";
            LocaleHelper.setLocale(requireContext(), lang);
            requireActivity().recreate(); // Refresh UI
        });

        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}