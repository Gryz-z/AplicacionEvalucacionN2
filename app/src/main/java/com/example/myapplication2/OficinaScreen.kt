package com.example.myapplication2

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.delay

@Composable
fun OficinaScreen(navController: NavController) {

    // Variables de estado
    val doorStatus = remember { mutableStateOf("Cerrada") }
    val enteredCode = remember { mutableStateOf("") }
    val correctCode = "5678"
    val context = LocalContext.current

    // Temporizador de 5 segundos
    LaunchedEffect(doorStatus.value) {
        if (doorStatus.value == "Abierta") {
            delay(5000) // Espera 5 segundos
            doorStatus.value = "Cerrada" // Se cierra sola
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize() // Ocupa toda la pantalla
            .padding(horizontal = 16.dp) // Padding solo en los lados
            .statusBarsPadding(), // <-- Empuja el contenido debajo de la barra de estado
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top // Pone el contenido arriba
    ) {
        Text(
            text = "Puerta Oficina",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(32.dp))

        // Indicador de Estado
        Text(
            text = "Estado: ${doorStatus.value}",
            fontSize = 22.sp,
            fontWeight = FontWeight.Medium,
            color = if (doorStatus.value == "Abierta") Color(0xFF4CAF50) else Color.Red
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Visualizador del código
        Text(
            text = if (enteredCode.value.isEmpty()) "Ingrese Código" else enteredCode.value.map { '*' }.joinToString(" "),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF212121))
                .padding(16.dp),
            textAlign = TextAlign.Center
            // El color del texto será blanco (tomado del tema)
        )
        Spacer(modifier = Modifier.height(32.dp))

        // Teclado Numérico
        NumericKeypad(
            onNumberClick = { digit ->
                // Solo añade números si la puerta está cerrada y el código tiene menos de 4 dígitos
                if (doorStatus.value == "Cerrada" && enteredCode.value.length < 4) {
                    enteredCode.value += digit
                }
            },
            onClearClick = {
                enteredCode.value = "" // Borra el código
            },
            onEnterClick = {
                // Solo se puede "Enter" si la puerta está cerrada
                if (doorStatus.value == "Cerrada") {
                    if (enteredCode.value == correctCode) {
                        // Correcto
                        doorStatus.value = "Abierta"
                        Toast.makeText(context, "Acceso Concedido", Toast.LENGTH_SHORT).show()
                    } else {
                        // Incorrecto
                        Toast.makeText(context, "Código Incorrecto", Toast.LENGTH_SHORT).show()
                    }
                    enteredCode.value = "" // Limpia el código después del intento
                }
            }
        )
    }
}