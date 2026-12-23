package com.consentwise.app.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.consentwise.app.R;
import com.consentwise.app.model.AppInfo;
import com.consentwise.app.model.AssessmentResult;
import com.consentwise.app.model.PermissionInfo;
import com.consentwise.app.model.ScanResult;
import com.consentwise.app.viewmodel.PrivacyViewModel;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class AppDetailsFragment extends Fragment {

    private PrivacyViewModel viewModel;
    private PermissionListAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_app_details, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        viewModel = new ViewModelProvider(requireActivity()).get(PrivacyViewModel.class);

        TextView tvTitle = view.findViewById(R.id.tv_detail_title);
        TextView tvMeta = view.findViewById(R.id.tv_detail_meta);
        TextView tvCounts = view.findViewById(R.id.tv_detail_counts);
        TextView tvExposure = view.findViewById(R.id.tv_detail_exposure);
        TextView tvCaveats = view.findViewById(R.id.tv_detail_caveats);
        RecyclerView rvPerms = view.findViewById(R.id.rv_permissions);

        adapter = new PermissionListAdapter();
        rvPerms.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvPerms.setAdapter(adapter);

        viewModel.getCurrentScan().observe(getViewLifecycleOwner(), scan ->
                render(scan, viewModel.getSelectedPackage().getValue(),
                        tvTitle, tvMeta, tvCounts, tvExposure, tvCaveats));

        viewModel.getSelectedPackage().observe(getViewLifecycleOwner(), pkg ->
                render(viewModel.getCurrentScan().getValue(), pkg,
                        tvTitle, tvMeta, tvCounts, tvExposure, tvCaveats));
    }

    private void render(ScanResult scan, String pkg,
                        TextView tvTitle, TextView tvMeta, TextView tvCounts,
                        TextView tvExposure, TextView tvCaveats) {
        if (scan == null || pkg == null) {
            tvTitle.setText("No application selected");
            tvExposure.setText("Unavailable");
            return;
        }

        AppInfo selectedApp = null;
        for (AppInfo a : scan.getApps()) {
            if (a.getPackageName().equals(pkg)) {
                selectedApp = a;
                break;
            }
        }
        if (selectedApp == null) {
            tvTitle.setText(pkg);
            return;
        }

        tvTitle.setText(selectedApp.getLabel());
        tvMeta.setText(selectedApp.getPackageName() + " | v" + selectedApp.getVersionCode()
                + " | " + selectedApp.getCategory());

        int out = scan.getGraphResult() != null ? scan.getGraphResult().getOutDegree(pkg) : 0;
        int in = scan.getGraphResult() != null ? scan.getGraphResult().getInDegree(pkg) : 0;
        tvCounts.setText(String.format(Locale.US, "Confirmed outgoing: %d   |   Confirmed incoming: %d", out, in));

        AssessmentResult assessment = null;
        for (AssessmentResult ar : scan.getAssessments()) {
            if (ar.getSourcePackage().equals(pkg)) {
                assessment = ar;
                break;
            }
        }
        if (assessment != null) {
            String scoreStr = assessment.getScore() != null
                    ? String.format(Locale.US, "%.1f%%", assessment.getScore())
                    : "Unavailable (0 resolved weighted targets)";
            tvExposure.setText("Weighted Exposure: " + scoreStr + " | " + assessment.getEvidenceSummary());

            tvCaveats.setText("Caveats: " + assessment.getCaveats());
        } else {
            tvExposure.setText("Weighted Exposure: Unavailable");
            tvCaveats.setText("Caveats: No assessment recorded yet.");
        }

        List<PermissionInfo> filtered = new ArrayList<>();
        for (PermissionInfo p : scan.getPermissions()) {
            if (p.getPackageName().equals(pkg)) filtered.add(p);
        }
        adapter.submitData(filtered);
    }
}
