package com.example.proyectointermodular.datos

import com.example.proyectointermodular.conexion.ProyectoServicioApi
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit

interface ContenedorApp {

    val proyectoRepositorio: ProyectoRepositorio
}

class ContenedorAppProyecto : ContenedorApp {
    private val baseUrl = "http://10.0.2.2:3000"

    private val json = Json { ignoreUnknownKeys = true }

    private val retrofit = Retrofit.Builder()
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .baseUrl(baseUrl)
        .build()

    private val servicioRetrofit: ProyectoServicioApi by lazy {
        retrofit.create(ProyectoServicioApi::class.java)
    }

    override val proyectoRepositorio: ProyectoRepositorio by lazy {
        ConexionProyectoRepositorio(servicioRetrofit)
    }
}