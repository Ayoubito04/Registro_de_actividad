package com.example.registro_actividad.model

import java.text.SimpleDateFormat
import java.util.Date

class ActivitySession(
    val actividad: String,
    val duracion: Int,
    val fechaHora: Long = System.currentTimeMillis() //Obtiene el tiempo actual en milisegundos

){

    fun getActivityType():String{  //Aquí creamos un función que detecte elñ tipo de actividad depiendo del nombre
        return when(actividad.toLowerCase()){
            "correr","caminar","bicicleta","nadar"->"Cardio"
            "pesas","levantamiento de pesas","entrenamiento de fuerza"->"Fuerza"
            "yoga","pilates","estiramiento"->"Flexibilidad"
             else -> actividad.toLowerCase()

        }
        //En el caso de que no coincida con ninguno de los casos,como Cardio,fuerza,flexzibilidad se considerará unicamente el nombre de la actividad como tipo de actividad
    }
    fun getFormattedTime(FormatString:String="dd/mm/yyyy  hh:mm:ss"):String{
         //Aquí buscamos obtener la fecha y hora en un formato legible para el usuario
       val Date= Date(fechaHora)
        //Convertimos la cadena de texto a un objeto Date
        val formater= SimpleDateFormat(FormatString)
        return formater.format(Date)
        //Aquí lo reotrnamos a un formato legible


    }
}