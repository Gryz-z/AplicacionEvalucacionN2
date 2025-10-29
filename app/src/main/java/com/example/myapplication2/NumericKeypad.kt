package com.example.myapplication2 // Asegúrate que coincida con tu paquete

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun NumericKeypad(
    onNumberClick: (String) -> Unit,
    onClearClick: () -> Unit,
    onEnterClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Fila 1: 1, 2, 3
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            KeypadButton(onClick = { onNumberClick("1") }) { Text("1", fontSize = 24.sp, color = Color.White) }
            KeypadButton(onClick = { onNumberClick("2") }) { Text("2", fontSize = 24.sp, color = Color.White) }
            KeypadButton(onClick = { onNumberClick("3") }) { Text("3", fontSize = 24.sp, color = Color.White) }
        }
        Spacer(modifier = Modifier.height(16.dp))

        // Fila 2: 4, 5, 6
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            KeypadButton(onClick = { onNumberClick("4") }) { Text("4", fontSize = 24.sp, color = Color.White) }
            KeypadButton(onClick = { onNumberClick("5") }) { Text("5", fontSize = 24.sp, color = Color.White) }
            KeypadButton(onClick = { onNumberClick("6") }) { Text("6", fontSize = 24.sp, color = Color.White) }
        }
        Spacer(modifier = Modifier.height(16.dp))

        // Fila 3: 7, 8, 9
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            KeypadButton(onClick = { onNumberClick("7") }) { Text("7", fontSize = 24.sp, color = Color.White) }
            KeypadButton(onClick = { onNumberClick("8") }) { Text("8", fontSize = 24.sp, color = Color.White) }
            KeypadButton(onClick = { onNumberClick("9") }) { Text("9", fontSize = 24.sp, color = Color.White) }
        }
        Spacer(modifier = Modifier.height(16.dp))

        // Fila 4: Borrar, 0, Enter
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            KeypadButton(onClick = { onClearClick() }, color = Color(0xFFF44336)) {
                Icon(Icons.Filled.ArrowBack, "Borrar", tint = Color.White)
            }

            KeypadButton(onClick = { onNumberClick("0") }) { Text("0", fontSize = 24.sp, color = Color.White) }

            KeypadButton(onClick = { onEnterClick() }, color = Color(0xFF4CAF50)) {
                Icon(Icons.Filled.Check, "Enter", tint = Color.White)
            }
        }
    }
}

@Composable
private fun KeypadButton(
    onClick: () -> Unit,
    color: Color = Color.DarkGray,
    content: @Composable () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .size(90.dp),
        shape = RectangleShape,
        colors = ButtonDefaults.buttonColors(containerColor = color)
    ) {
        content()
    }
}