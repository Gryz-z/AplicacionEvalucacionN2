package com.example.myapplication2 // Asegúrate que coincida con tu paquete

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun DoorListScreen(navController: NavController) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Seleccionar Puerta", fontSize = 28.sp)
        Spacer(modifier = Modifier.height(48.dp))

        // Botón 1: Arduino (Placeholder)
        Button(
            onClick = {
                // Esto es un placeholder, como discutimos
                Toast.makeText(context, "Implementación WiFi de Arduino pendiente", Toast.LENGTH_LONG).show()
            },
            modifier = Modifier.width(280.dp)
        ) {
            Text("Arduino (WiFi R4)")
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Botón 2: Puerta Oficina (Simulación)
        Button(
            onClick = {
                // Navega a la pantalla de la oficina
                navController.navigate("oficina")
            },
            modifier = Modifier.width(280.dp)
        ) {
            Text("Puerta Oficina")
        }
    }
}