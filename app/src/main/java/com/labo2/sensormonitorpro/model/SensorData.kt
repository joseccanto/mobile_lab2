package com.labo2.sensormonitorpro.model
/**
 * Data Class que representa la lectura de un sensor .
 * El campo " value " es Double ? ( anulable ) para simular
 * sensores desconectados o con fallo de hardware .
 */
data class SensorData (
    val id: Int ,
    val label : String ,
    val value : Double ?,
    val unit : String
)
// Funcion de extension con Operador Elvis (?:) para
// devolver "--" cuando el valor sea nulo .
fun SensorData.getReading (): String = "${ value ?: " --"} $unit "