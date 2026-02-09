package com.example.proyectointermodular.ui.pantallas

import android.graphics.drawable.shapes.Shape
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.proyectointermodular.R

@Composable
fun PantallaLogin(
 modifier: Modifier = Modifier
) {

 // Estados
 var usuario by remember { mutableStateOf("") }
 var password by remember { mutableStateOf("") }

 Box(
  modifier = modifier.fillMaxSize(),
  contentAlignment = Alignment.Center
 ) {
  Column(
   modifier = Modifier.padding(20.dp),
   horizontalAlignment = Alignment.CenterHorizontally
  ) {

   Image(
    painter = painterResource(R.drawable.prana_flow),
    contentDescription = null,
    modifier = Modifier.size(70.dp)
   ) // Aquí cierra la imagen

   Spacer(modifier = Modifier.height(20.dp))

   TextField(
    value = usuario,
    onValueChange = { usuario = it },
    modifier = Modifier
     .fillMaxWidth()
     .padding(vertical = 8.dp),
    label = { Text(stringResource(R.string.usuario_login)) },
    singleLine = true
   ) // Aquí cierra el textfield usuario

   TextField(
    value = password,
    onValueChange = { password = it },
    modifier = Modifier
     .fillMaxWidth()
     .padding(vertical = 8.dp),
    label = { Text(stringResource(R.string.password_login)) },
    singleLine = true,
    visualTransformation = PasswordVisualTransformation()
   ) // Aquí cierra el textfield password

   Spacer(modifier = Modifier.height(20.dp))

//   Button(
//    onClick = {
//     // Aquí iría la lógica del login
//     // ejemplo: viewModel.login(usuario, password)
//    },
//    modifier = Modifier.fillMaxWidth()
//   ) {
//    Text(text = stringResource(R.string.login))
//   }
  }
 }
}
