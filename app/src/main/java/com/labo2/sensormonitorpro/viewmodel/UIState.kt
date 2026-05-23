package com.labo2.sensormonitorpro.viewmodel
import com.labo2.sensormonitorpro.model.SensorData
sealed class UIState {
    data object Loading : UIState ()
    data class Success (val sensors : List < SensorData >) : UIState ()
    data class Error (val message : String ) : UIState ()
}