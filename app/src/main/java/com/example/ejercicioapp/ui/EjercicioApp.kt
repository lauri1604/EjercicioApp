package com.example.ejercicioapp.ui
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ejercicioapp.ui.screens.InicioScreen
import com.example.ejercicioapp.ui.screens.ResumenScreen

private object EjercicioApp{
    const val Inicio = "inicio"
    const val Resumen = "resumen"
}

@Composable
fun EjercicioApp() {
    val ejercicioController = rememberNavController()
    val ejercicioViewModel: EjercicioViewModel = viewModel()
    val uiState by ejercicioViewModel.uiState.collectAsStateWithLifecycle()
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        NavHost(
            navController = ejercicioController,
            startDestination = EjercicioApp.Inicio,
            modifier = Modifier.fillMaxSize().padding(innerPadding)
        ) {
            composable(EjercicioApp.Inicio) {
                InicioScreen(
                    minutos = uiState.minutos,
                    onAñadir10Minutos = { ejercicioViewModel.añadir10Minutos() },
                    onReiniciarMinutos = { ejercicioViewModel.reiniciarMinutos() },
                    onResumen = { ejercicioController.navigate(EjercicioApp.Resumen) }
                )
            }
            composable(EjercicioApp.Resumen) {
                ResumenScreen(
                    minutos = uiState.minutos,
                    onVolver = { ejercicioController.popBackStack() }
                )
            }
        }
    }
}