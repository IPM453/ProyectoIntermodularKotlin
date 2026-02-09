package com.example.proyectointermodular.modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable



@Serializable
data class Reserva(

    @SerialName(value = "id_reserva")
    val id_reserva: String = "",
    @SerialName(value = "id_cliente")
    val id_cliente: String = "",
    @SerialName (value = "id_clase")
    val id_clase: String = "",
    //@SerialName(value = "fecha_reserva")
    //val fecha_reserva: LocalDate,
    @SerialName(value = "estado")
    val estado: String = "",

    val sala: Sala,
    val clase: Clase
)
