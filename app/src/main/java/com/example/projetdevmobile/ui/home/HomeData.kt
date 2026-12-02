package com.example.projetdevmobile.ui.home

import androidx.annotation.DrawableRes
import com.example.projetdevmobile.R

data class HeroSlide(
    @param:DrawableRes val imageRes: Int,
    val titleStart: String,
    val titleAccent: String,
    val subtitle: String
)

data class SpecialtyItem(
    val id: String,
    val label: String,
    @param:DrawableRes val iconRes: Int? = null
)

data class Doctor(
    val id: Int,
    val name: String,
    val specialtyId: String,
    val specialtyLabel: String,
    @param:DrawableRes val photoRes: Int,
    val isAvailable: Boolean = true
)

object HomeSampleData {
    val heroSlides = listOf(
        HeroSlide(
            imageRes = R.drawable.reserva,
            titleStart = "Rejoignez notre ",
            titleAccent = "Communauté",
            subtitle = "Prenez rendez-vous facilement avec nos spécialistes et suivez votre santé au quotidien."
        ),
        HeroSlide(
            imageRes = R.drawable.homme,
            titleStart = "Des médecins ",
            titleAccent = "Qualifiés",
            subtitle = "Une équipe pluridisciplinaire à votre écoute : cardiologie, ophtalmologie, dentisterie et plus."
        ),
        HeroSlide(
            imageRes = R.drawable.staf,
            titleStart = "Votre clinique ",
            titleAccent = "Connectée",
            subtitle = "Consultez la disponibilité en temps réel et réservez votre consultation en quelques clics."
        )
    )

    val specialties = listOf(
        SpecialtyItem(id = "all", label = "Tous", iconRes = null),
        SpecialtyItem(id = "general", label = "Médecine générale", iconRes = R.drawable.family),
        SpecialtyItem(id = "cardio", label = "Cardiologie", iconRes = R.drawable.heart),
        SpecialtyItem(id = "ophtalmo", label = "Ophtalmologie", iconRes = R.drawable.yeux),
        SpecialtyItem(id = "dentiste", label = "Dentisterie", iconRes = R.drawable.dentist),
        SpecialtyItem(id = "pneumo", label = "Pneumologie", iconRes = R.drawable.poumon),
        SpecialtyItem(id = "ortho", label = "Orthopédie", iconRes = R.drawable.os),
        SpecialtyItem(id = "dermato", label = "Dermatologie", iconRes = R.drawable.skin),
        SpecialtyItem(id = "urgence", label = "Urgences", iconRes = R.drawable.ambulance),
        SpecialtyItem(id = "psy", label = "Psychologie", iconRes = R.drawable.brain)
    )

    val doctors = listOf(
        Doctor(
            id = 1,
            name = "Dr. Mohamed Amine",
            specialtyId = "cardio",
            specialtyLabel = "Cardiologue",
            photoRes = R.drawable.doc1
        ),
        Doctor(
            id = 2,
            name = "Dr. Hind Nadim",
            specialtyId = "dentiste",
            specialtyLabel = "Dentiste",
            photoRes = R.drawable.doc2
        ),
        Doctor(
            id = 3,
            name = "Dr. Mariam Zakoun",
            specialtyId = "ophtalmo",
            specialtyLabel = "Ophtalmologue",
            photoRes = R.drawable.doc9
        ),
        Doctor(
            id = 4,
            name = "Dr. Bouchra Lalami",
            specialtyId = "pneumo",
            specialtyLabel = "Pneumologue",
            photoRes = R.drawable.doc11
        ),
        Doctor(
            id = 5,
            name = "Dr. Fadloulah Ahmed",
            specialtyId = "ortho",
            specialtyLabel = "Orthopédiste",
            photoRes = R.drawable.doc12
        ),
        Doctor(
            id = 6,
            name = "Dr. Fadoua Iklim",
            specialtyId = "dentiste",
            specialtyLabel = "Dentiste",
            photoRes = R.drawable.doc13
        ),
        Doctor(
            id = 7,
            name = "Dr. Farid Badri",
            specialtyId = "general",
            specialtyLabel = "Médecin généraliste",
            photoRes = R.drawable.doc14
        ),
        Doctor(
            id = 8,
            name = "Dr. Intissar El Jazouli",
            specialtyId = "dermato",
            specialtyLabel = "Dermatologue",
            photoRes = R.drawable.doc15
        )
    )
}
