package com.pestalert.ui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.gson.Gson;
import com.pestalert.data.DatabaseHelper;
import com.pestalert.databinding.FragmentMapBinding;
import com.pestalert.model.PestReport;
import java.util.List;

public class MapFragment extends Fragment {
    private FragmentMapBinding binding;
    private DatabaseHelper dbHelper;
    private Gson gson = new Gson();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentMapBinding.inflate(inflater, container, false);
        dbHelper = new DatabaseHelper(requireContext());
        
        setupWebView();
        
        return binding.getRoot();
    }

    private void setupWebView() {
        WebSettings settings = binding.mapWebview.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        
        binding.mapWebview.addJavascriptInterface(new AndroidBridge(), "AndroidBridge");
        binding.mapWebview.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                pushMarkersToMap();
                updateMapWithCurrentLocation();
            }
        });
        
        binding.mapWebview.loadUrl("file:///android_asset/map_index.html");
    }

    public void updateMapWithCurrentLocation() {
        android.util.Pair<Double, Double> loc = dbHelper.getLastKnownLocation();
        if (loc != null && binding != null) {
            binding.mapWebview.post(() -> 
                binding.mapWebview.evaluateJavascript("updateUserLocation(" + loc.first + ", " + loc.second + ")", null)
            );
        }
    }

    private void pushMarkersToMap() {
        List<PestReport> reports = dbHelper.getAllReports();
        String json = gson.toJson(reports);
        binding.mapWebview.post(() -> 
            binding.mapWebview.evaluateJavascript("showMarkers('" + json + "')", null)
        );
    }

    public class AndroidBridge {
        @JavascriptInterface
        public void onMapReady() {
            pushMarkersToMap();
            updateMapWithCurrentLocation();
        }

        @JavascriptInterface
        public void openReport(int reportId) {
            android.content.Intent intent = new android.content.Intent(requireContext(), com.pestalert.ui.ReportDetailActivity.class);
            intent.putExtra("report_id", reportId);
            startActivity(intent);
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}