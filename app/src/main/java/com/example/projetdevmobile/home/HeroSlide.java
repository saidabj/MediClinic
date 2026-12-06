package com.example.projetdevmobile.home;

import androidx.annotation.DrawableRes;

public class HeroSlide {
    @DrawableRes
    private final int imageRes;
    private final String titleStart;
    private final String titleAccent;
    private final String subtitle;

    public HeroSlide(@DrawableRes int imageRes, String titleStart, String titleAccent, String subtitle) {
        this.imageRes = imageRes;
        this.titleStart = titleStart;
        this.titleAccent = titleAccent;
        this.subtitle = subtitle;
    }

    public int getImageRes() {
        return imageRes;
    }

    public String getTitleStart() {
        return titleStart;
    }

    public String getTitleAccent() {
        return titleAccent;
    }

    public String getSubtitle() {
        return subtitle;
    }
}
