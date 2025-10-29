package com.example.myapplication2

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun RegisterScreen(navController: NavController) {
    val newUsername = remember { mutableStateOf("") }
    val newPassword = remember { mutableStateOf("") }
    val confirmPassword = remember { mutableStateOf("") }
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(text = "Registro de Usuario", fontSize = 28.sp)
        Spacer(modifier = Modifier.height(48.dp))

        OutlinedTextField(
            value = newUsername.value,
            onValueChange = { newUsername.value = it },
            label = { Text("Nuevo Usuario") }
        )
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = newPassword.value,
            onValueChange = { newPassword.value = it },
            label = { Text("Contraseña") },
            visualTransformation = PasswordVisualTransformation()
        )
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = confirmPassword.value,
            onValueChange = { confirmPassword.value = it },
            label = { Text("Confirmar Contraseña") },
            visualTransformation = PasswordVisualTransformation()
        )
        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                // --- LÓGICA DE REGISTRO REAL (con BD Falsa) ---
                val username = newUsername.value
                val password = newPassword.value

                if (username.isEmpty() || password.isEmpty()) {
                    Toast.makeText(context, "Complete todos los campos", Toast.LENGTH_SHORT).show()
                } else if (password != confirmPassword.value) {
                    Toast.makeText(context, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show()
                } else {
                    // Intentamos registrar en nuestra BD Falsa
                    val success = FakeDatabase.registerUser(username, password)

                    if (success) {
                        Toast.makeText(context, "Usuario '$username' registrado", Toast.LENGTH_LONG).show()
                        navController.popBackStack() // Vuelve a la pantalla de Login
                    } else {
                        Toast.makeText(context, "El usuario '$username' ya existe", Toast.LENGTH_SHORT).show()
                    }
                }
            },
            modifier = Modifier.width(280.dp)
        ) {
            Text("Registrar")
        }
    }
}