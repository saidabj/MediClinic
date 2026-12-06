package com.example.projetdevmobile.home;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projetdevmobile.R;

import java.util.List;

public class HeroSliderAdapter extends RecyclerView.Adapter<HeroSliderAdapter.HeroViewHolder> {

    private final List<HeroSlide> slides;

    public HeroSliderAdapter(List<HeroSlide> slides) {
        this.slides = slides;
    }

    @NonNull
    @Override
    public HeroViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_hero_slide, parent, false);
        return new HeroViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HeroViewHolder holder, int position) {
        HeroSlide slide = slides.get(position);
        holder.ivHeroImage.setImageResource(slide.getImageRes());
        holder.tvHeroSubtitle.setText(slide.getSubtitle());

        int darkColor = ContextCompat.getColor(holder.itemView.getContext(), R.color.medi_text_primary);
        int blueColor = ContextCompat.getColor(holder.itemView.getContext(), R.color.medi_blue);

        SpannableStringBuilder titleBuilder = new SpannableStringBuilder();
        titleBuilder.append(slide.getTitleStart());
        titleBuilder.setSpan(
                new ForegroundColorSpan(darkColor),
                0,
                slide.getTitleStart().length(),
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        );
        int accentStart = titleBuilder.length();
        titleBuilder.append(slide.getTitleAccent());
        titleBuilder.setSpan(
                new ForegroundColorSpan(blueColor),
                accentStart,
                titleBuilder.length(),
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        );
        holder.tvHeroTitle.setText(titleBuilder);
    }

    @Override
    public int getItemCount() {
        return slides.size();
    }

    static class HeroViewHolder extends RecyclerView.ViewHolder {
        final ImageView ivHeroImage;
        final TextView tvHeroTitle;
        final TextView tvHeroSubtitle;

        HeroViewHolder(@NonNull View itemView) {
            super(itemView);
            ivHeroImage = itemView.findViewById(R.id.ivHeroImage);
            tvHeroTitle = itemView.findViewById(R.id.tvHeroTitle);
            tvHeroSubtitle = itemView.findViewById(R.id.tvHeroSubtitle);
        }
    }
}
