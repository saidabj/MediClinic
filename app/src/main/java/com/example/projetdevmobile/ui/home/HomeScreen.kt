package com.example.projetdevmobile.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projetdevmobile.ui.theme.MediBackground
import com.example.projetdevmobile.ui.theme.MediBlue
import com.example.projetdevmobile.ui.theme.MediTextPrimary
import com.example.projetdevmobile.ui.theme.MediTextSecondary
import com.example.projetdevmobile.ui.theme.ProjetdevmobileTheme
import kotlinx.coroutines.launch

@Composable
fun HomeScreen() {
    var searchQuery by remember { mutableStateOf("") }
    var selectedSpecialtyId by remember { mutableStateOf("all") }
    var selectedNav by remember { mutableStateOf(HomeNavDestination.ACCUEIL) }
    var doctorToReserve by remember { mutableStateOf<Doctor?>(null) }

    val listState = rememberLazyListState()
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    val filteredDoctors = remember(searchQuery, selectedSpecialtyId) {
        HomeSampleData.doctors.filter { doctor ->
            val matchesSpecialty =
                selectedSpecialtyId == "all" || doctor.specialtyId == selectedSpecialtyId
            val matchesQuery = searchQuery.isBlank() ||
                doctor.name.contains(searchQuery, ignoreCase = true) ||
                doctor.specialtyLabel.contains(searchQuery, ignoreCase = true)
            matchesSpecialty && matchesQuery
        }
    }

    val doctorRows = remember(filteredDoctors) {
        filteredDoctors.chunked(2)
    }

    fun showMessage(msg: String) {
        coroutineScope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(msg)
        }
    }

    fun scrollToSection(dest: HomeNavDestination) {
        selectedNav = dest
        coroutineScope.launch {
            val targetIndex = when (dest) {
                HomeNavDestination.ACCUEIL -> 0
                HomeNavDestination.SPECIALITES -> 2
                HomeNavDestination.RESERVATION -> 3
                HomeNavDestination.CONTACT -> 4 + maxOf(doctorRows.size, 1)
            }
            listState.animateScrollToItem(targetIndex)
        }
    }

    Scaffold(
        containerColor = MediBackground,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            MediClinicHeader(
                selectedNav = selectedNav,
                onNavClick = ::scrollToSection,
                onLoginClick = {
                    showMessage("Écran Connexion — bientôt disponible")
                },
                onLogoutClick = {
                    showMessage("Session fermée")
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Index 0: Hero Carousel
            item(key = "hero") {
                Spacer(modifier = Modifier.height(14.dp))
                HeroCarouselSection(slides = HomeSampleData.heroSlides)
                Spacer(modifier = Modifier.height(18.dp))
            }

            // Index 1: Search Bar
            item(key = "search") {
                DoctorSearchBar(
                    query = searchQuery,
                    onQueryChange = { searchQuery = it }
                )
                Spacer(modifier = Modifier.height(16.dp))
            }

            // Index 2: Specialties Section
            item(key = "specialties") {
                Column {
                    Text(
                        text = "Spécialités médicales",
                        color = MediTextPrimary,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    SpecialtiesRow(
                        specialties = HomeSampleData.specialties,
                        selectedSpecialtyId = selectedSpecialtyId,
                        onSpecialtySelect = { selectedSpecialtyId = it }
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                }
            }

            // Index 3: Doctors Section Title
            item(key = "doctors_header") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Nos médecins",
                        color = MediTextPrimary,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${filteredDoctors.size} disponible(s)",
                        color = MediTextSecondary,
                        fontSize = 12.sp
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
            }

            // Doctor 2-column rows or empty state
            if (doctorRows.isEmpty()) {
                item(key = "empty_doctors") {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp, vertical = 32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Aucun médecin ne correspond à votre recherche.",
                            color = MediTextSecondary,
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        OutlinedButton(
                            onClick = {
                                searchQuery = ""
                                selectedSpecialtyId = "all"
                            },
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text("Afficher tous les médecins", color = MediBlue)
                        }
                    }
                }
            } else {
                items(
                    items = doctorRows,
                    key = { row -> row.joinToString("-") { it.id.toString() } }
                ) { rowDoctors ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                            .padding(bottom = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        DoctorCard(
                            doctor = rowDoctors[0],
                            onReserveClick = { doctorToReserve = it },
                            modifier = Modifier.weight(1f)
                        )
                        if (rowDoctors.size > 1) {
                            DoctorCard(
                                doctor = rowDoctors[1],
                                onReserveClick = { doctorToReserve = it },
                                modifier = Modifier.weight(1f)
                            )
                        } else {
                            Box(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }

            // Footer
            item(key = "footer") {
                Spacer(modifier = Modifier.height(18.dp))
                MediClinicFooter(
                    onQuickLinkClick = ::scrollToSection,
                    onSocialClick = { network ->
                        showMessage("MediClinic sur $network")
                    }
                )
            }
        }
    }

    doctorToReserve?.let { doctor ->
        AlertDialog(
            onDismissRequest = { doctorToReserve = null },
            title = {
                Text(
                    text = "Réserver un rendez-vous",
                    fontWeight = FontWeight.Bold,
                    color = MediTextPrimary
                )
            },
            text = {
                Text(
                    text = "Vous avez sélectionné ${doctor.name} (${doctor.specialtyLabel}). La prise de rendez-vous sera bientôt connectée.",
                    color = MediTextSecondary
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        val name = doctor.name
                        doctorToReserve = null
                        showMessage("Demande enregistrée pour $name")
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MediBlue)
                ) {
                    Text("Confirmer", color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = { doctorToReserve = null }) {
                    Text("Annuler", color = MediTextSecondary)
                }
            }
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    ProjetdevmobileTheme {
        HomeScreen()
    }
}
