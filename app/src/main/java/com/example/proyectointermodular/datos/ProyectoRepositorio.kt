package com.example.proyectointermodular.datos

import com.example.proyectointermodular.conexion.ProyectoServicioApi



interface ProyectoRepositorio {
//    suspend fun obtenerTrabajadores(): List<>
//    suspend fun insertarTrabajador(trabajador: Trabajador): Trabajador
//    suspend fun actualizarTrabajador(id: String, trabajador: Trabajador): Trabajador
//    suspend fun eliminarTrabajador(id: String): Trabajador
}

class ConexionProyectoRepositorio(
    private val proyectoServicioApi: ProyectoServicioApi
) : ProyectoRepositorio {
//    override suspend fun obtenerTrabajadores(): List<Trabajador> = trabajadoresServicioApi.obtenerTrabajadores()
//    override suspend fun insertarTrabajador(trabajador: Trabajador):Trabajador = trabajadoresServicioApi.insertarTrabajador(trabajador)
//    override suspend fun actualizarTrabajador(id: String, trabajador: Trabajador): Trabajador  = trabajadoresServicioApi.actualizarTrabajador(id, trabajador)
//    override suspend fun eliminarTrabajador(id: String): Trabajador = trabajadoresServicioApi.eliminarTrabajador(id)
}