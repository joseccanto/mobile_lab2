package com.labo2.sensormonitorpro.viewmodel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.labo2.sensormonitorpro.model.SensorData
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


class SensorViewModel : ViewModel () {
    // Flujo MUTABLE : solo el ViewModel puede modificarlo ( private )
    private val _uiState = MutableStateFlow < UIState >( UIState . Loading )
    // Flujo INMUTABLE : la UI solo puede leerlo
    val uiState : StateFlow < UIState > = _uiState . asStateFlow ()
    init {
        viewModelScope . launch {
            delay (2000) // Simula la lectura de un hardware real
            _uiState . value = UIState . Success ( listOf (
                SensorData (1 , " Temperatura ", 24.5 , "C") ,
                SensorData (2 , " Humedad ", null , " %") // Valor nulo de prueba
            ) )
        }
    }
}
