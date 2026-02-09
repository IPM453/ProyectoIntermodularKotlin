package com.example.proyectointermodular.modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Sala (

    @SerialName(value = "id_sala")
    val id_sala: String = "",
    @SerialName(value = "nombre")
    val nombre: String = "",
    @SerialName(value = "capacidad")
    val capacidad: Int,

    )
