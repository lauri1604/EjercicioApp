package com.example.ejercicioapp.ui
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class EjercicioViewModel: ViewModel() {
    private val _uiState = MutableStateFlow(EjercicioUiState())
    val uiState = _uiState.asStateFlow()

    fun añadir10Minutos() {
        _uiState.update { it.copy(minutos = it.minutos + 10) }
    }

    fun reiniciarMinutos() {
        _uiState.update { it.copy(minutos = 0) }
    }
}