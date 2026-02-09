package com.example.proyectointermodular.modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Clase (

    @SerialName(value = "id_clase")
    val id_clase: String = "",
    //@SerialName(value = "fecha")
    //val fecha: LocalDate,
//    @SerialName(value = "hora_inicio")
//    val hora_inicio: Time,
//    @SerialName(value = "hora_fin")
//    val hora_fin: Time

)