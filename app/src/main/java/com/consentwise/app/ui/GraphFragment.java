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
import com.consentwise.app.model.AppInfo;
import com.consentwise.app.model.ScanResult;
import com.consentwise.app.model.VisibilityObservation;
import com.consentwise.app.viewmodel.PrivacyViewModel;

public class GraphFragment extends Fragment {

    private PrivacyViewModel viewModel;
    private VisibilityGraphView graphView;
    private EdgeListAdapter edgeAdapter;
    private VisibilityGraphView.FilterMode currentFilter = VisibilityGraphView.FilterMode.ALL;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_graph, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        viewModel = new ViewModelProvider(requireActivity()).get(PrivacyViewModel.class);

        graphView = view.findViewById(R.id.visibility_graph_view);
        TextView tvSelection = view.findViewById(R.id.tv_graph_selection);
        Button btnAll = view.findViewById(R.id.btn_filter_all);
        Button btnOut = view.findViewById(R.id.btn_filter_outgoing);
        Button btnIn = view.findViewById(R.id.btn_filter_incoming);
        RecyclerView rvEdges = view.findViewById(R.id.rv_edges);

        edgeAdapter = new EdgeListAdapter();
        rvEdges.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvEdges.setAdapter(edgeAdapter);

        graphView.setOnSelectionListener(new VisibilityGraphView.OnSelectionListener() {
            @Override
            public void onNodeSelected(AppInfo app) {
                viewModel.selectApp(app.getPackageName());
                tvSelection.setText("Selected node: " + app.getLabel() + " (" + app.getCategory() + ")");
            }

            @Override
            public void onEdgeSelected(VisibilityObservation obs) {
                tvSelection.setText("Edge: " + obs.getSourcePackage() + " -> " + obs.getTargetPackage()
                        + " [" + obs.getStatus().name() + "] — " + obs.getReason());
            }
        });

        btnAll.setOnClickListener(v -> {
            currentFilter = VisibilityGraphView.FilterMode.ALL;
            updateGraph();
        });
        btnOut.setOnClickListener(v -> {
            currentFilter = VisibilityGraphView.FilterMode.OUTGOING;
            updateGraph();
        });
        btnIn.setOnClickListener(v -> {
            currentFilter = VisibilityGraphView.FilterMode.INCOMING;
            updateGraph();
        });

        viewModel.getCurrentScan().observe(getViewLifecycleOwner(), scan -> updateGraph());
        viewModel.getSelectedPackage().observe(getViewLifecycleOwner(), pkg -> updateGraph());
    }

    private void updateGraph() {
        ScanResult scan = viewModel.getCurrentScan().getValue();
        if (scan == null) return;
        graphView.setGraphData(
                scan.getApps(),
                scan.getObservations(),
                viewModel.getSelectedPackage().getValue(),
                currentFilter
        );
        edgeAdapter.submitData(scan.getObservations());
    }
}
