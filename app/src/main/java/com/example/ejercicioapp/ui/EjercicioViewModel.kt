package com.example.ejercicioapp.ui
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class EjercicioViewModel: ViewModel() {
    private val _uistate = MutableStateFlow(EjercicioUiState())
    val uiState = _uistate.asStateFlow()

    fun añadir10Minutos() {
        _uistate.update { it.copy(minutos = it.minutos + 10) }
    }

    fun reiniciarMinutos() {
        _uistate.update { it.copy(minutos = 0) }
    }
}