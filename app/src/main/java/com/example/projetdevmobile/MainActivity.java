package com.example.projetdevmobile;

import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.example.projetdevmobile.home.Doctor;
import com.example.projetdevmobile.home.DoctorAdapter;
import com.example.projetdevmobile.home.HeroSlide;
import com.example.projetdevmobile.home.HeroSliderAdapter;
import com.example.projetdevmobile.home.HomeSampleData;
import com.example.projetdevmobile.home.SpecialtyAdapter;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private NestedScrollView scrollViewMain;
    private ViewPager2 viewPagerHero;
    private LinearLayout layoutHeroDots;
    private EditText etSearchDoctor;
    private ImageView btnClearSearch;
    private TextView tvDoctorCount;
    private RecyclerView rvDoctors;
    private LinearLayout layoutEmptyDoctors;
    private View sectionSpecialtiesTitle;
    private View sectionDoctorsHeader;
    private View footerSection;

    private TextView navAccueil;
    private TextView navSpecialites;
    private TextView navReservation;
    private TextView navContact;

    private SpecialtyAdapter specialtyAdapter;
    private DoctorAdapter doctorAdapter;

    private final List<Doctor> allDoctors = HomeSampleData.getDoctors();
    private final List<HeroSlide> heroSlides = HomeSampleData.getHeroSlides();
    private String selectedSpecialtyId = "all";
    private String searchQuery = "";

    private final Handler sliderHandler = new Handler(Looper.getMainLooper());
    private final Runnable sliderRunnable = new Runnable() {
        @Override
        public void run() {
            if (heroSlides.isEmpty()) {
                return;
            }
            int nextPage = (viewPagerHero.getCurrentItem() + 1) % heroSlides.size();
            viewPagerHero.setCurrentItem(nextPage, true);
            sliderHandler.postDelayed(this, 4500L);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bindViews();
        setupBrandTitle();
        setupHeaderActions();
        setupHeroCarousel();
        setupSearchBar();
        setupSpecialties();
        setupDoctorsGrid();
        setupFooter();
        filterDoctors();
    }

    private void bindViews() {
        scrollViewMain = findViewById(R.id.scrollViewMain);
        viewPagerHero = findViewById(R.id.viewPagerHero);
        layoutHeroDots = findViewById(R.id.layoutHeroDots);
        etSearchDoctor = findViewById(R.id.etSearchDoctor);
        btnClearSearch = findViewById(R.id.btnClearSearch);
        tvDoctorCount = findViewById(R.id.tvDoctorCount);
        rvDoctors = findViewById(R.id.rvDoctors);
        layoutEmptyDoctors = findViewById(R.id.layoutEmptyDoctors);
        sectionSpecialtiesTitle = findViewById(R.id.sectionSpecialtiesTitle);
        sectionDoctorsHeader = findViewById(R.id.sectionDoctorsHeader);
        footerSection = findViewById(R.id.footerSection);

        navAccueil = findViewById(R.id.navAccueil);
        navSpecialites = findViewById(R.id.navSpecialites);
        navReservation = findViewById(R.id.navReservation);
        navContact = findViewById(R.id.navContact);
    }

    private void setupBrandTitle() {
        TextView tvBrandName = findViewById(R.id.tvBrandName);
        int dark = ContextCompat.getColor(this, R.color.medi_text_primary);
        int blue = ContextCompat.getColor(this, R.color.medi_blue);

        SpannableStringBuilder builder = new SpannableStringBuilder("MediClinic");
        builder.setSpan(new ForegroundColorSpan(dark), 0, 4, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        builder.setSpan(new ForegroundColorSpan(blue), 4, builder.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        tvBrandName.setText(builder);
    }

    private void setupHeaderActions() {
        findViewById(R.id.layoutBrandLogo).setOnClickListener(v -> scrollToTarget(navAccueil, null));

        findViewById(R.id.btnLogin).setOnClickListener(v ->
                Toast.makeText(this, "Écran Connexion — bientôt disponible", Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.btnLogout).setOnClickListener(v ->
                Toast.makeText(this, "Session fermée", Toast.LENGTH_SHORT).show()
        );

        navAccueil.setOnClickListener(v -> scrollToTarget(navAccueil, null));
        navSpecialites.setOnClickListener(v -> scrollToTarget(navSpecialites, sectionSpecialtiesTitle));
        navReservation.setOnClickListener(v -> scrollToTarget(navReservation, sectionDoctorsHeader));
        navContact.setOnClickListener(v -> scrollToTarget(navContact, footerSection));
    }

    private void setupHeroCarousel() {
        HeroSliderAdapter heroAdapter = new HeroSliderAdapter(heroSlides);
        viewPagerHero.setAdapter(heroAdapter);
        updateHeroDots(0);

        viewPagerHero.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                updateHeroDots(position);
            }
        });
    }

    private void updateHeroDots(int activePosition) {
        layoutHeroDots.removeAllViews();
        float density = getResources().getDisplayMetrics().density;

        for (int i = 0; i < heroSlides.size(); i++) {
            View dot = new View(this);
            boolean active = (i == activePosition);
            int widthPx = (int) ((active ? 18 : 6) * density);
            int heightPx = (int) (6 * density);
            int marginPx = (int) (3 * density);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(widthPx, heightPx);
            params.setMargins(marginPx, 0, marginPx, 0);
            dot.setLayoutParams(params);
            dot.setBackgroundResource(active ? R.drawable.bg_dot_active : R.drawable.bg_dot_inactive);
            layoutHeroDots.addView(dot);
        }
    }

    private void setupSearchBar() {
        etSearchDoctor.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                searchQuery = s == null ? "" : s.toString().trim();
                btnClearSearch.setVisibility(searchQuery.isEmpty() ? View.GONE : View.VISIBLE);
                filterDoctors();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        btnClearSearch.setOnClickListener(v -> etSearchDoctor.setText(""));
        findViewById(R.id.btnResetFilters).setOnClickListener(v -> {
            selectedSpecialtyId = "all";
            specialtyAdapter.setSelectedId("all");
            etSearchDoctor.setText("");
            filterDoctors();
        });
    }

    private void setupSpecialties() {
        RecyclerView rvSpecialties = findViewById(R.id.rvSpecialties);
        rvSpecialties.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        );
        specialtyAdapter = new SpecialtyAdapter(HomeSampleData.getSpecialties(), specialty -> {
            selectedSpecialtyId = specialty.getId();
            specialtyAdapter.setSelectedId(selectedSpecialtyId);
            filterDoctors();
        });
        rvSpecialties.setAdapter(specialtyAdapter);
    }

    private void setupDoctorsGrid() {
        rvDoctors.setLayoutManager(new GridLayoutManager(this, 2));
        doctorAdapter = new DoctorAdapter(allDoctors, this::showReserveDialog);
        rvDoctors.setAdapter(doctorAdapter);
    }

    private void setupFooter() {
        findViewById(R.id.footerLinkAccueil).setOnClickListener(v -> scrollToTarget(navAccueil, null));
        findViewById(R.id.footerLinkSpecialites).setOnClickListener(v ->
                scrollToTarget(navSpecialites, sectionSpecialtiesTitle)
        );
        findViewById(R.id.footerLinkReservation).setOnClickListener(v ->
                scrollToTarget(navReservation, sectionDoctorsHeader)
        );
        findViewById(R.id.footerLinkContact).setOnClickListener(v ->
                scrollToTarget(navContact, footerSection)
        );

        findViewById(R.id.btnSocialFacebook).setOnClickListener(v ->
                Toast.makeText(this, "MediClinic sur Facebook", Toast.LENGTH_SHORT).show()
        );
        findViewById(R.id.btnSocialTwitter).setOnClickListener(v ->
                Toast.makeText(this, "MediClinic sur Twitter", Toast.LENGTH_SHORT).show()
        );
        findViewById(R.id.btnSocialInstagram).setOnClickListener(v ->
                Toast.makeText(this, "MediClinic sur Instagram", Toast.LENGTH_SHORT).show()
        );
    }

    private void filterDoctors() {
        List<Doctor> filtered = new ArrayList<>();
        String queryLower = searchQuery.toLowerCase(Locale.getDefault());

        for (Doctor doctor : allDoctors) {
            boolean matchesSpecialty =
                    "all".equals(selectedSpecialtyId) || doctor.getSpecialtyId().equals(selectedSpecialtyId);
            boolean matchesQuery = queryLower.isEmpty()
                    || doctor.getName().toLowerCase(Locale.getDefault()).contains(queryLower)
                    || doctor.getSpecialtyLabel().toLowerCase(Locale.getDefault()).contains(queryLower);

            if (matchesSpecialty && matchesQuery) {
                filtered.add(doctor);
            }
        }

        doctorAdapter.updateList(filtered);
        tvDoctorCount.setText(filtered.size() + " disponible(s)");

        if (filtered.isEmpty()) {
            rvDoctors.setVisibility(View.GONE);
            layoutEmptyDoctors.setVisibility(View.VISIBLE);
        } else {
            rvDoctors.setVisibility(View.VISIBLE);
            layoutEmptyDoctors.setVisibility(View.GONE);
        }
    }

    private void showReserveDialog(Doctor doctor) {
        new AlertDialog.Builder(this)
                .setTitle("Réserver un rendez-vous")
                .setMessage("Vous avez sélectionné " + doctor.getName()
                        + " (" + doctor.getSpecialtyLabel() + ").\nLa prise de rendez-vous sera bientôt connectée.")
                .setPositiveButton("Confirmer", (dialog, which) ->
                        Toast.makeText(
                                this,
                                "Demande enregistrée pour " + doctor.getName(),
                                Toast.LENGTH_SHORT
                        ).show()
                )
                .setNegativeButton("Annuler", null)
                .show();
    }

    private void scrollToTarget(TextView selectedTab, View targetView) {
        highlightNavTab(selectedTab);
        scrollViewMain.post(() -> {
            if (targetView == null) {
                scrollViewMain.smoothScrollTo(0, 0);
            } else {
                scrollViewMain.smoothScrollTo(0, targetView.getTop());
            }
        });
    }

    private void highlightNavTab(TextView selectedTab) {
        TextView[] tabs = {navAccueil, navSpecialites, navReservation, navContact};
        int blue = ContextCompat.getColor(this, R.color.medi_blue);
        int dark = ContextCompat.getColor(this, R.color.medi_text_primary);

        for (TextView tab : tabs) {
            if (tab == selectedTab) {
                tab.setBackgroundResource(R.drawable.bg_nav_selected);
                tab.setTextColor(blue);
                tab.setTypeface(null, Typeface.BOLD);
            } else {
                tab.setBackground(null);
                tab.setTextColor(dark);
                tab.setTypeface(null, Typeface.NORMAL);
            }
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        sliderHandler.postDelayed(sliderRunnable, 4500L);
    }

    @Override
    protected void onPause() {
        super.onPause();
        sliderHandler.removeCallbacks(sliderRunnable);
    }
}
