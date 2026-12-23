package com.consentwise.app.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.consentwise.app.R;
import com.consentwise.app.model.PermissionInfo;

import java.util.ArrayList;
import java.util.List;

public class PermissionListAdapter extends RecyclerView.Adapter<PermissionListAdapter.ViewHolder> {

    private List<PermissionInfo> items = new ArrayList<>();

    public void submitData(List<PermissionInfo> list) {
        this.items = list == null ? new ArrayList<>() : list;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_permission, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PermissionInfo p = items.get(position);
        String shortName = p.getName();
        int dot = shortName.lastIndexOf('.');
        if (dot >= 0 && dot < shortName.length() - 1) {
            shortName = shortName.substring(dot + 1);
        }
        holder.name.setText(shortName);
        holder.full.setText(p.getName());
        holder.status.setText(p.getGrantStatus());
        holder.necessity.setText("Review: " + p.getNecessityLabel());

        String grantStatus = p.getGrantStatus();

        int colorRes;
        if ("GRANTED".equalsIgnoreCase(grantStatus)) {
            colorRes = R.color.status_visible;
        } else if ("DENIED".equalsIgnoreCase(grantStatus)) {
            colorRes = R.color.status_not_visible;
        } else {
            colorRes = R.color.status_unknown;
        }
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final TextView name;
        final TextView full;
        final TextView status;
        final TextView necessity;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.tv_perm_name);
            full = itemView.findViewById(R.id.tv_perm_full);
            status = itemView.findViewById(R.id.tv_perm_status);
            necessity = itemView.findViewById(R.id.tv_perm_necessity);
        }
    }
}
