package com.example.myapplication2.ui.theme // Asegúrate que coincida con tu paquete

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color // <-- IMPORTANTE
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// --- Paleta de colores para el TEMA OSCURO ---
// (No necesitas tocar Color.kt, lo definimos aquí)
private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80,

    // --- NUESTRO CAMBIO ---
    // Aquí definimos el fondo de la app como Negro
    background = Color.Black,
    // -----------------------

    surface = Color(0xFF1C1B1F), // Color de "superficies" (como tarjetas)
    onPrimary = Color(0xFF381E72),
    onSecondary = Color(0xFF332D41),
    onTertiary = Color(0xFF492532),
    onBackground = Color(0xFFE6E1E5), // Texto sobre el fondo negro
    onSurface = Color(0xFFE6E1E5)  // Texto sobre las superficies
)

// No usaremos esta paleta, pero la dejamos por si acaso
private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40
    /* ... otros colores ... */
)

@Composable
fun MyApplication2Theme(
    darkTheme: Boolean = true, // <-- FORZAMOS A TRUE
    dynamicColor: Boolean = false, // <-- Desactivamos colores dinámicos
    content: @Composable () -> Unit
) {
    // --- LÓGICA MODIFICADA ---
    // Ya no preguntamos si el sistema está en modo oscuro,
    // simplemente usamos nuestro DarkColorScheme siempre.
    val colorScheme = DarkColorScheme
    // -------------------------

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb() // Barra de estado negra
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}