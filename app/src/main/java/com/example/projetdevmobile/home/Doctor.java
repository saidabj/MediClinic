package com.example.projetdevmobile.home;

import androidx.annotation.DrawableRes;

public class Doctor {
    private final int id;
    private final String name;
    private final String specialtyId;
    private final String specialtyLabel;
    @DrawableRes
    private final int photoRes;
    private final boolean available;

    public Doctor(
            int id,
            String name,
            String specialtyId,
            String specialtyLabel,
            @DrawableRes int photoRes,
            boolean available
    ) {
        this.id = id;
        this.name = name;
        this.specialtyId = specialtyId;
        this.specialtyLabel = specialtyLabel;
        this.photoRes = photoRes;
        this.available = available;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSpecialtyId() {
        return specialtyId;
    }

    public String getSpecialtyLabel() {
        return specialtyLabel;
    }

    public int getPhotoRes() {
        return photoRes;
    }

    public boolean isAvailable() {
        return available;
    }
}
