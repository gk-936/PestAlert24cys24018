package com.pestalert.ui.adapters;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.pestalert.ui.fragments.Step1Fragment;
import com.pestalert.ui.fragments.Step2Fragment;
import com.pestalert.ui.fragments.Step3Fragment;

public class CreateReportAdapter extends FragmentStateAdapter {

    public CreateReportAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0: return new Step1Fragment();
            case 1: return new Step2Fragment();
            case 2: return new Step3Fragment();
            default: return new Step1Fragment();
        }
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}