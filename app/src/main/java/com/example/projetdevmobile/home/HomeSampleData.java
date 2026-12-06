package com.example.projetdevmobile.home;

import com.example.projetdevmobile.R;

import java.util.Arrays;
import java.util.List;

public final class HomeSampleData {

    private HomeSampleData() {
    }

    public static List<HeroSlide> getHeroSlides() {
        return Arrays.asList(
                new HeroSlide(
                        R.drawable.reserva,
                        "Rejoignez notre ",
                        "Communauté",
                        "Prenez rendez-vous facilement avec nos spécialistes et suivez votre santé au quotidien."
                ),
                new HeroSlide(
                        R.drawable.homme,
                        "Des médecins ",
                        "Qualifiés",
                        "Une équipe pluridisciplinaire à votre écoute : cardiologie, ophtalmologie, dentisterie et plus."
                ),
                new HeroSlide(
                        R.drawable.staf,
                        "Votre clinique ",
                        "Connectée",
                        "Consultez la disponibilité en temps réel et réservez votre consultation en quelques clics."
                )
        );
    }

    public static List<SpecialtyItem> getSpecialties() {
        return Arrays.asList(
                new SpecialtyItem("all", "Tous", 0),
                new SpecialtyItem("general", "Médecine générale", R.drawable.family),
                new SpecialtyItem("cardio", "Cardiologie", R.drawable.heart),
                new SpecialtyItem("ophtalmo", "Ophtalmologie", R.drawable.yeux),
                new SpecialtyItem("dentiste", "Dentisterie", R.drawable.dentist),
                new SpecialtyItem("pneumo", "Pneumologie", R.drawable.poumon),
                new SpecialtyItem("ortho", "Orthopédie", R.drawable.os),
                new SpecialtyItem("dermato", "Dermatologie", R.drawable.skin),
                new SpecialtyItem("urgence", "Urgences", R.drawable.ambulance),
                new SpecialtyItem("psy", "Psychologie", R.drawable.brain)
        );
    }

    public static List<Doctor> getDoctors() {
        return Arrays.asList(
                new Doctor(1, "Dr. Mohamed Amine", "cardio", "Cardiologue", R.drawable.doc1, true),
                new Doctor(2, "Dr. Hind Nadim", "dentiste", "Dentiste", R.drawable.doc2, true),
                new Doctor(3, "Dr. Mariam Zakoun", "ophtalmo", "Ophtalmologue", R.drawable.doc9, true),
                new Doctor(4, "Dr. Bouchra Lalami", "pneumo", "Pneumologue", R.drawable.doc11, true),
                new Doctor(5, "Dr. Fadloulah Ahmed", "ortho", "Orthopédiste", R.drawable.doc12, true),
                new Doctor(6, "Dr. Fadoua Iklim", "dentiste", "Dentiste", R.drawable.doc13, true),
                new Doctor(7, "Dr. Farid Badri", "general", "Médecin généraliste", R.drawable.doc14, true),
                new Doctor(8, "Dr. Intissar El Jazouli", "dermato", "Dermatologue", R.drawable.doc15, true)
        );
    }
}
