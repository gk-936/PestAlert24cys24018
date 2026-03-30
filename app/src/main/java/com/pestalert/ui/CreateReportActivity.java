package com.pestalert.ui;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.location.Address;
import android.location.Geocoder;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.Priority;
import com.pestalert.data.DatabaseHelper;
import com.pestalert.databinding.ActivityCreateReportBinding;
import com.pestalert.model.PestReport;
import com.pestalert.ui.adapters.CreateReportAdapter;
import com.pestalert.ui.fragments.Step1Fragment;
import com.pestalert.ui.fragments.Step3Fragment;
import com.pestalert.util.LocaleHelper;
import java.io.IOException;
import java.util.List;
import java.util.Locale;

public class CreateReportActivity extends AppCompatActivity {

    private ActivityCreateReportBinding binding;
    private PestReport currentReport = new PestReport();
    private DatabaseHelper dbHelper;
    private FusedLocationProviderClient fusedLocationClient;
    private CreateReportAdapter adapter;

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LocaleHelper.onAttach(newBase));
    }

    private final ActivityResultLauncher<String[]> permissionLauncher = registerForActivityResult(
            new ActivityResultContracts.RequestMultiplePermissions(),
            result -> {
                if (Boolean.TRUE.equals(result.getOrDefault(Manifest.permission.ACCESS_FINE_LOCATION, false))) {
                    fetchLocation();
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCreateReportBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        dbHelper = new DatabaseHelper(this);
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        adapter = new CreateReportAdapter(this);
        binding.viewPager.setAdapter(adapter);
        binding.viewPager.setUserInputEnabled(false);

        binding.btnNext.setOnClickListener(v -> {
            int current = binding.viewPager.getCurrentItem();
            if (current == 0) {
                Step1Fragment step1 = (Step1Fragment) getSupportFragmentManager().findFragmentByTag("f0");
                if (step1 != null) {
                    currentReport.setCrop(step1.getCrop());
                    currentReport.setPest(step1.getPest());
                    currentReport.setSeverity(step1.getSeverity());
                }
            }
            
            if (current < 2) {
                binding.viewPager.setCurrentItem(current + 1);
            } else {
                saveReport();
            }
        });

        binding.btnPrev.setOnClickListener(v -> {
            int current = binding.viewPager.getCurrentItem();
            if (current > 0) {
                binding.viewPager.setCurrentItem(current - 1);
            }
        });

        binding.viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                binding.btnPrev.setVisibility(position == 0 ? View.GONE : View.VISIBLE);
                binding.btnNext.setText(position == 2 ? "Generate Report" : "Next");
                
                if (position == 2) {
                    permissionLauncher.launch(new String[]{
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    });
                }
            }
        });

        binding.toolbar.setNavigationOnClickListener(v -> finish());
    }

    private void fetchLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return;
        }

        fusedLocationClient.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, null)
                .addOnSuccessListener(this, location -> {
                    if (location != null) {
                        currentReport.setLatitude(location.getLatitude());
                        currentReport.setLongitude(location.getLongitude());
                        updateLocality(location.getLatitude(), location.getLongitude());
                    } else {
                        Toast.makeText(this, "Unable to get location. Ensure GPS is on.", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void updateLocality(double lat, double lng) {
        Geocoder geocoder = new Geocoder(this, Locale.getDefault());
        try {
            List<Address> addresses = geocoder.getFromLocation(lat, lng, 1);
            if (addresses != null && !addresses.isEmpty()) {
                String locality = addresses.get(0).getLocality();
                if (locality == null) locality = addresses.get(0).getSubAdminArea();
                currentReport.setLocality(locality != null ? locality : "Unknown Location");
                
                Step3Fragment step3 = (Step3Fragment) getSupportFragmentManager().findFragmentByTag("f2");
                if (step3 != null) {
                    step3.setLocationData(lat, lng, currentReport.getLocality());
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1001 && resultCode == RESULT_OK && data != null) {
            Bitmap photo = (Bitmap) data.getExtras().get("data");
            com.pestalert.ui.fragments.Step2Fragment step2 = (com.pestalert.ui.fragments.Step2Fragment) getSupportFragmentManager().findFragmentByTag("f1");
            if (step2 != null) {
                step2.setPreviewImage(photo);
                currentReport.setImagePath("internal_storage_placeholder_" + System.currentTimeMillis());
            }
        }
    }

    private void saveReport() {
        if (currentReport.getCrop() == null || currentReport.getCrop().isEmpty()) {
            Toast.makeText(this, "Crop info is missing", Toast.LENGTH_SHORT).show();
            binding.viewPager.setCurrentItem(0);
            return;
        }
        currentReport.setTimestamp(System.currentTimeMillis());
        long id = dbHelper.insertReport(currentReport);
        if (id != -1) {
            Toast.makeText(this, "Report Generated Successfully", Toast.LENGTH_SHORT).show();
            finish();
        }
    }
}