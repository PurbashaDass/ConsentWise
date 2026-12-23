package com.consentwise.app.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.consentwise.app.R;
import com.consentwise.app.model.ScanRecord;
import com.consentwise.app.viewmodel.PrivacyViewModel;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DashboardFragment extends Fragment {

    private PrivacyViewModel viewModel;
    private AppListAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_dashboard, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        viewModel = new ViewModelProvider(requireActivity()).get(PrivacyViewModel.class);

        Button btnScan = view.findViewById(R.id.btn_run_scan);
        ProgressBar progress = view.findViewById(R.id.progress_scan);
        TextView tvStatus = view.findViewById(R.id.tv_scan_status);
        TextView tvCoverage = view.findViewById(R.id.tv_scan_coverage);
        TextView tvScopeTime = view.findViewById(R.id.tv_scan_scope_time);
        RecyclerView rvApps = view.findViewById(R.id.rv_apps);

        adapter = new AppListAdapter(app -> {
            viewModel.selectApp(app.getPackageName());
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).navigateToTab(R.id.nav_details);
            }
        });
        rvApps.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvApps.setAdapter(adapter);

        btnScan.setOnClickListener(v -> viewModel.runDemoScan());

        viewModel.getUiState().observe(getViewLifecycleOwner(), state -> {
            if (state == PrivacyViewModel.UiState.PENDING) {
                progress.setVisibility(View.VISIBLE);
                btnScan.setEnabled(false);
                tvStatus.setText("Status: PENDING (loading synthetic fixture...)");
            } else if (state == PrivacyViewModel.UiState.ERROR) {
                progress.setVisibility(View.GONE);
                btnScan.setEnabled(true);
                tvStatus.setText("Status: ERROR");
            } else {
                progress.setVisibility(View.GONE);
                btnScan.setEnabled(true);
            }
        });

        viewModel.getErrorMessage().observe(getViewLifecycleOwner(), msg -> {
            if (msg != null && !msg.isEmpty()) {
                tvStatus.setText("Error: " + msg);
            }
        });

        viewModel.getCurrentScan().observe(getViewLifecycleOwner(), scanResult -> {
            if (scanResult == null) return;
            ScanRecord r = scanResult.getScanRecord();
            tvStatus.setText("Status: " + r.getCompletionStatus() + (r.isSyntheticDemo() ? " (MOCK DEMO)" : ""));
            tvCoverage.setText(String.format(Locale.US,
                    "Resolved / Eligible pairs: %d / %d (%.1f%%)",
                    r.getResolvedPairs(), r.getEligiblePairs(), r.getCoveragePercent()));

            String formattedTime = new SimpleDateFormat("MMM dd, HH:mm:ss", Locale.US)
                    .format(new Date(r.getTimestamp()));
            tvScopeTime.setText("Scope: " + r.getScope() + " | API " + r.getAndroidApi() + " | Updated: " + formattedTime);
            adapter.submitData(scanResult.getApps(), scanResult.getAssessments());
        });
    }
}
