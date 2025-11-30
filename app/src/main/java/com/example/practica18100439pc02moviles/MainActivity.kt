package com.example.practica18100439pc02moviles

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.practica18100439pc02moviles.presentation.GameViewModel
import com.example.practica18100439pc02moviles.ui.theme.Practica18100439pc02movilesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val nav = rememberNavController()
            val viewModel = GameViewModel()

            NavHost(navController = nav, startDestination = "home") {
                composable("home") { HomeScreen(viewModel, nav) }
                composable("result") { ResultScreen(viewModel) }
            }
        }

    }
}



