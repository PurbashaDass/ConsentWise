package com.consentwise.app.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.consentwise.app.R;
import com.consentwise.app.model.ScanRecord;
import com.consentwise.app.model.ScanResult;
import com.consentwise.app.viewmodel.PrivacyViewModel;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class HistoryFragment extends Fragment {

    private PrivacyViewModel viewModel;
    private HistoryChangeAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_history, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        viewModel = new ViewModelProvider(requireActivity()).get(PrivacyViewModel.class);

        TextView tvSummary = view.findViewById(R.id.tv_history_summary);
        TextView tvEmpty = view.findViewById(R.id.tv_history_empty);
        Button btnCompareDemo = view.findViewById(R.id.btn_trigger_second_scan);
        RecyclerView rvChanges = view.findViewById(R.id.rv_history_changes);

        adapter = new HistoryChangeAdapter();
        rvChanges.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvChanges.setAdapter(adapter);

        btnCompareDemo.setOnClickListener(v -> viewModel.runDemoScan());

        viewModel.getCurrentScan().observe(getViewLifecycleOwner(), curr -> updateHeader(tvSummary));
        viewModel.getPreviousScan().observe(getViewLifecycleOwner(), prev -> updateHeader(tvSummary));

        viewModel.getHistoryChanges().observe(getViewLifecycleOwner(), changes -> {
            if (changes == null || changes.isEmpty()) {
                tvEmpty.setVisibility(View.VISIBLE);
                rvChanges.setVisibility(View.GONE);
            } else {
                tvEmpty.setVisibility(View.GONE);
                rvChanges.setVisibility(View.VISIBLE);
                adapter.submitData(changes);
            }
        });
    }

    private void updateHeader(TextView tvSummary) {
        ScanResult curr = viewModel.getCurrentScan().getValue();
        ScanResult prev = viewModel.getPreviousScan().getValue();
        SimpleDateFormat fmt = new SimpleDateFormat("MMM dd, HH:mm:ss", Locale.US);

        if (curr == null) {
            tvSummary.setText("No scans recorded yet.");
            return;
        }
        ScanRecord cr = curr.getScanRecord();

        if (prev == null) {
            tvSummary.setText(
                    "Current scan: " + cr.getId()
                            + " (" + fmt.format(new Date(cr.getTimestamp())) + ")\n"
                            + "Run a second mock scan to compare visibility changes."
            );
        } else {
            ScanRecord pr = prev.getScanRecord();

            tvSummary.setText(
                    "Comparing " + pr.getId() + " -> " + cr.getId()
                            + "\nLatest: " + fmt.format(new Date(cr.getTimestamp()))
            );
        }


    }
}
