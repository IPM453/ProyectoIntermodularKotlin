package com.example.proyectointermodular.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.automirrored.outlined.List
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.List
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.proyectointermodular.R
import com.example.proyectointermodular.modelo.RutaNavigationBar
import com.example.proyectointermodular.ui.pantallas.PantallaInicio
import com.example.proyectointermodular.ui.pantallas.PantallaPerfil
import com.example.proyectointermodular.ui.pantallas.PantallaReservas

enum class Pantallas (@StringRes val titulo: Int) {
    Inicio (titulo = R.string.pantalla_inicio),
    Reservas (titulo = R.string.pantalla_reservas),
    Perfil(titulo = R.string.pantalla_perfil),

    NuevaReserva (titulo = R.string.nueva_reserva),

    EditarReserva (titulo = R.string.editar_reserva)
}

val listaRutas = listOf(
    RutaNavigationBar(Pantallas.Inicio.titulo, Pantallas.Inicio.name, Icons.Filled.Home, Icons.Outlined.Home),
    RutaNavigationBar(Pantallas.Reservas.titulo, Pantallas.Reservas.name, Icons.AutoMirrored.Filled.List, Icons.AutoMirrored.Outlined.List),
    RutaNavigationBar(Pantallas.Perfil.titulo, Pantallas.Perfil.name, Icons.Filled.AccountCircle, Icons.Outlined.AccountCircle)
)

@Composable
fun ProyectoApp(
    navController: NavHostController = rememberNavController()
) {
    var selectedItem by remember { mutableStateOf(0) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                listaRutas.forEachIndexed { indice, ruta ->
                    NavigationBarItem(
                        icon = {
                            if (selectedItem == indice) {
                                Icon(
                                    imageVector = ruta.iconoLleno,
                                    contentDescription = stringResource(id = ruta.nombre)
                                )
                            } else {
                                Icon(
                                    imageVector = ruta.iconoVacio,
                                    contentDescription = stringResource(id = ruta.nombre)
                                )
                            }
                        },
                        label = { Text(stringResource(id = ruta.nombre)) },
                        selected = selectedItem == indice,
                        onClick = {
                            selectedItem = indice
                            navController.navigate(ruta.ruta)
                        }
                    )
                }
            }
        }, modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        NavHost(
        navController = navController,
        startDestination = Pantallas.Inicio.name,
        modifier = Modifier.padding(innerPadding)
    ) {

           composable (route = Pantallas.Inicio.name) {
               PantallaInicio (
                   modifier = Modifier.fillMaxSize()
               )
           }
            composable(route = Pantallas.Reservas.name) {
                PantallaReservas (
                    modifier = Modifier.fillMaxSize()
                )
            }

            composable (route = Pantallas.Perfil.name) {
                PantallaPerfil (
                    modifier = Modifier.fillMaxSize()
                )
            }

        }

        }
}






