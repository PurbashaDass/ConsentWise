package com.consentwise.app.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.consentwise.app.R;
import com.consentwise.app.repository.HistoryComparator;

import java.util.ArrayList;
import java.util.List;

public class HistoryChangeAdapter extends RecyclerView.Adapter<HistoryChangeAdapter.ViewHolder> {

    private List<HistoryComparator.HistoryChange> items = new ArrayList<>();

    public void submitData(List<HistoryComparator.HistoryChange> list) {
        this.items = list == null ? new ArrayList<>() : list;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_history_change, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        HistoryComparator.HistoryChange c = items.get(position);
        String title = c.getTargetPackage().isEmpty()
                ? shortPkg(c.getSourcePackage())
                : shortPkg(c.getSourcePackage()) + " -> " + shortPkg(c.getTargetPackage());
        holder.pair.setText(title);
        holder.type.setText(c.getChangeType().name());
        holder.detail.setText(c.getDetail());

        int colorRes;
        switch (c.getChangeType()) {
            case NEWLY_VISIBLE:
                colorRes = R.color.status_visible;
                break;
            case REMOVED_VISIBILITY:
                colorRes = R.color.status_not_visible;
                break;
            case NEWLY_RESOLVED:
                colorRes = R.color.accent_teal;
                break;
            case BECAME_UNKNOWN:
                colorRes = R.color.status_unknown;
                break;
            default:
                colorRes = R.color.text_secondary;
                break;
        }
        holder.type.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), colorRes));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    private String shortPkg(String pkg) {
        int idx = pkg.lastIndexOf('.');
        return idx >= 0 ? pkg.substring(idx + 1) : pkg;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final TextView pair;
        final TextView type;
        final TextView detail;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            pair = itemView.findViewById(R.id.tv_change_pair);
            type = itemView.findViewById(R.id.tv_change_type);
            detail = itemView.findViewById(R.id.tv_change_detail);
        }
    }
}
