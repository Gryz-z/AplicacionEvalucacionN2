package com.example.myapplication2 // Asegúrate que coincida con tu paquete

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun LoginScreen(navController: NavController) {
    // Variables para guardar lo que escribe el usuario
    val username = remember { mutableStateOf("") }
    val password = remember { mutableStateOf("") }
    val context = LocalContext.current // Contexto para mostrar Toasts

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(text = "Iniciar Sesión", fontSize = 28.sp)
        Spacer(modifier = Modifier.height(48.dp))

        // Campo de texto para el usuario
        OutlinedTextField(
            value = username.value,
            onValueChange = { username.value = it },
            label = { Text("Usuario") }
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Campo de texto para la contraseña
        OutlinedTextField(
            value = password.value,
            onValueChange = { password.value = it },
            label = { Text("Contraseña") },
            visualTransformation = PasswordVisualTransformation() // Oculta la contraseña
        )
        Spacer(modifier = Modifier.height(32.dp))

        // Botón de Ingresar (CORREGIDO y MEJORADO)
        Button(
            onClick = {
                // --- LÓGICA DE LOGIN REAL (con BD Falsa) ---
                val inputUser = username.value
                val inputPass = password.value

                // Intentamos loguear con nuestra BD Falsa
                if (FakeDatabase.loginUser(inputUser, inputPass)) {
                    Toast.makeText(context, "Acceso concedido", Toast.LENGTH_SHORT).show()

                    // Navega a la lista de puertas y limpia la pila de navegación
                    navController.navigate("doorList") {
                        popUpTo("login") { inclusive = true }
                    }
                } else {
                    Toast.makeText(context, "Usuario o contraseña incorrectos", Toast.LENGTH_LONG).show()
                }
            },
            modifier = Modifier.width(280.dp)
        ) {
            Text("Ingresar") // <-- Texto del botón
        }
        Spacer(modifier = Modifier.height(24.dp))

        // Texto para ir a Registro (CORREGIDO)
        ClickableText(
            text = AnnotatedString("¿No tienes cuenta? Regístrate aquí"),
            onClick = { offset ->
                navController.navigate("register") // Navega a la pantalla de registro
            },
            style = TextStyle(
                color = MaterialTheme.colorScheme.primary,
                textDecoration = TextDecoration.Underline
            )
        )
    }
}