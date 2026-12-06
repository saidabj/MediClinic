package com.example.projetdevmobile.home;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projetdevmobile.R;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;

public class DoctorAdapter extends RecyclerView.Adapter<DoctorAdapter.DoctorViewHolder> {

    public interface OnReserveClickListener {
        void onReserveClick(Doctor doctor);
    }

    private final List<Doctor> doctors = new ArrayList<>();
    private final OnReserveClickListener listener;

    public DoctorAdapter(List<Doctor> initialDoctors, OnReserveClickListener listener) {
        this.doctors.addAll(initialDoctors);
        this.listener = listener;
    }

    public void updateList(List<Doctor> filteredDoctors) {
        doctors.clear();
        doctors.addAll(filteredDoctors);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public DoctorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_doctor, parent, false);
        return new DoctorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DoctorViewHolder holder, int position) {
        Doctor doctor = doctors.get(position);
        holder.ivDoctorPhoto.setImageResource(doctor.getPhotoRes());
        holder.tvDoctorName.setText(doctor.getName());
        holder.tvDoctorSpecialty.setText(doctor.getSpecialtyLabel());

        if (doctor.isAvailable()) {
            holder.tvDoctorStatus.setText("Disponible");
            holder.tvDoctorStatus.setTextColor(
                    ContextCompat.getColor(holder.itemView.getContext(), R.color.medi_green_available)
            );
        } else {
            holder.tvDoctorStatus.setText("Indisponible");
            holder.tvDoctorStatus.setTextColor(
                    ContextCompat.getColor(holder.itemView.getContext(), R.color.medi_text_secondary)
            );
        }

        holder.btnReserve.setOnClickListener(v -> listener.onReserveClick(doctor));
    }

    @Override
    public int getItemCount() {
        return doctors.size();
    }

    static class DoctorViewHolder extends RecyclerView.ViewHolder {
        final ImageView ivDoctorPhoto;
        final TextView tvDoctorStatus;
        final TextView tvDoctorName;
        final TextView tvDoctorSpecialty;
        final MaterialButton btnReserve;

        DoctorViewHolder(@NonNull View itemView) {
            super(itemView);
            ivDoctorPhoto = itemView.findViewById(R.id.ivDoctorPhoto);
            tvDoctorStatus = itemView.findViewById(R.id.tvDoctorStatus);
            tvDoctorName = itemView.findViewById(R.id.tvDoctorName);
            tvDoctorSpecialty = itemView.findViewById(R.id.tvDoctorSpecialty);
            btnReserve = itemView.findViewById(R.id.btnReserve);
        }
    }
}
