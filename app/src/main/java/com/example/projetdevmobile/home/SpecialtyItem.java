package com.example.projetdevmobile.home;

import androidx.annotation.DrawableRes;

public class SpecialtyItem {
    private final String id;
    private final String label;
    @DrawableRes
    private final int iconRes;

    public SpecialtyItem(String id, String label, @DrawableRes int iconRes) {
        this.id = id;
        this.label = label;
        this.iconRes = iconRes;
    }

    public String getId() {
        return id;
    }

    public String getLabel() {
        return label;
    }

    public int getIconRes() {
        return iconRes;
    }
}
