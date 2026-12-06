package com.example.projetdevmobile.home;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projetdevmobile.R;

import java.util.List;

public class SpecialtyAdapter extends RecyclerView.Adapter<SpecialtyAdapter.SpecialtyViewHolder> {

    public interface OnSpecialtyClickListener {
        void onSpecialtyClick(SpecialtyItem specialty);
    }

    private final List<SpecialtyItem> specialties;
    private final OnSpecialtyClickListener listener;
    private String selectedId = "all";

    public SpecialtyAdapter(List<SpecialtyItem> specialties, OnSpecialtyClickListener listener) {
        this.specialties = specialties;
        this.listener = listener;
    }

    public void setSelectedId(String selectedId) {
        this.selectedId = selectedId;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public SpecialtyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_specialty, parent, false);
        return new SpecialtyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SpecialtyViewHolder holder, int position) {
        SpecialtyItem item = specialties.get(position);
        boolean isSelected = item.getId().equals(selectedId);

        holder.tvSpecialtyLabel.setText(item.getLabel());
        if (item.getIconRes() != 0) {
            holder.ivSpecialtyIcon.setVisibility(View.VISIBLE);
            holder.ivSpecialtyIcon.setImageResource(item.getIconRes());
        } else {
            holder.ivSpecialtyIcon.setVisibility(View.GONE);
        }

        if (isSelected) {
            holder.layoutRoot.setBackgroundResource(R.drawable.bg_specialty_selected);
            holder.tvSpecialtyLabel.setTextColor(
                    ContextCompat.getColor(holder.itemView.getContext(), R.color.white)
            );
        } else {
            holder.layoutRoot.setBackgroundResource(R.drawable.bg_specialty_default);
            holder.tvSpecialtyLabel.setTextColor(
                    ContextCompat.getColor(holder.itemView.getContext(), R.color.medi_text_primary)
            );
        }

        holder.layoutRoot.setOnClickListener(v -> listener.onSpecialtyClick(item));
    }

    @Override
    public int getItemCount() {
        return specialties.size();
    }

    static class SpecialtyViewHolder extends RecyclerView.ViewHolder {
        final LinearLayout layoutRoot;
        final ImageView ivSpecialtyIcon;
        final TextView tvSpecialtyLabel;

        SpecialtyViewHolder(@NonNull View itemView) {
            super(itemView);
            layoutRoot = itemView.findViewById(R.id.layoutSpecialtyRoot);
            ivSpecialtyIcon = itemView.findViewById(R.id.ivSpecialtyIcon);
            tvSpecialtyLabel = itemView.findViewById(R.id.tvSpecialtyLabel);
        }
    }
}
