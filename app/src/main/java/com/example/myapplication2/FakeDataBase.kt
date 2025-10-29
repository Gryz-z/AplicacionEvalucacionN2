package com.example.myapplication2 // Asegúrate que coincida con tu paquete

import java.security.MessageDigest

/**
 * Esto es un 'Singleton'. Actúa como nuestra base de datos en memoria.
 * AHORA INCLUYE HASHING DE CONTRASEÑAS (Simulación de cifrado).
 */
object FakeDatabase {

    // Un mapa para guardar usuarios (Key = Username, Value = HASH de la Password)
    val users = mutableMapOf<String, String>()

    // --- FUNCIÓN DE HASHING ---
    /**
     * Convierte una contraseña de texto plano en un hash SHA-256.
     * Esto simula el "cifrado de credenciales" que pide la rúbrica.
     */
    private fun hashPassword(password: String): String {
        val bytes = password.toByteArray()
        val md = MessageDigest.getInstance("SHA-256")
        val digest = md.digest(bytes)
        // Convierte el array de bytes a un string hexadecimal
        return digest.joinToString("") { "%02x".format(it) }
    }

    // Añadimos el usuario 'admin', pero ahora guardamos su HASH, no "1234"
    init {
        users["admin"] = hashPassword("1234")
    }

    /**
     * Intenta registrar un nuevo usuario.
     * Devuelve 'true' si fue exitoso, 'false' si el usuario ya existe.
     */
    fun registerUser(user: String, pass: String): Boolean {
        if (users.containsKey(user)) {
            return false // El usuario ya existe
        }

        val hashedPassword = hashPassword(pass)
        users[user] = hashedPassword

        return true // Usuario registrado
    }

    /**
     * Intenta loguear un usuario.
     * Devuelve 'true' si el usuario y la contraseña coinciden.
     */
    fun loginUser(user: String, pass: String): Boolean {
        // MODIFICADO: Comparamos hashes, no texto plano

        // 1. Obtenemos el hash que guardamos en la base de datos
        val storedHash = users[user]

        // 2. Si el usuario no existe, falla
        if (storedHash == null) {
            return false
        }

        // 3. Hasheamos la contraseña que el usuario acaba de escribir
        val inputHash = hashPassword(pass)

        // 4. Comparamos los dos hashes.
        return storedHash == inputHash // Devuelve 'true' si son idénticos
    }
}