package com.example.proyectointermodular

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.proyectointermodular.ui.ProyectoApp
import com.example.proyectointermodular.ui.pantallas.PantallaLogin
import com.example.proyectointermodular.ui.theme.ProyectoIntermodularTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProyectoIntermodularTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    ProyectoApp(
//
//                    )

                    PantallaLogin(

                    )
                }
            }
        }
    }
}