package com.example.projetdevmobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.projetdevmobile.ui.home.HomeScreen
import com.example.projetdevmobile.ui.theme.ProjetdevmobileTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProjetdevmobileTheme {
                HomeScreen()
            }
        }
    }
}
