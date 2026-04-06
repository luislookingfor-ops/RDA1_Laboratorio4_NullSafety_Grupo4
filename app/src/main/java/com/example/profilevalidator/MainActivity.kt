package com.example.profilevalidator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

// --- DATOS SIMULADOS ---
val avatarUrl: String? = null
val userBio: String? = "Desarrollador Android en formación."

// Simulamos una entrada de texto para el desafío extra
val inputSeguidores: String? = "abc"

// FILTRO DE SEGURIDAD: Convertimos texto a número, aseguramos que sea >= 0 y manejamos nulos
val followerCount: Int = inputSeguidores?.toIntOrNull()?.coerceAtLeast(0) ?: 0

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    UserProfileScreen()
                }
            }
        }
    }
}

@Composable
fun UserProfileScreen() {
    // Referencias locales para asegurar estabilidad
    val bioDisplay = userBio ?: "Biografía no disponible"
    val count = followerCount
    val avatar = avatarUrl

    // Lógica de colores basada en el filtro (count ya no es nulo)
    val statusColor = when {
        count > 1000 -> Color(0xFFFFD700) // Dorado
        count > 100 -> Color.Blue
        else -> Color.Gray
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Icono con validación de avatar
        Icon(
            imageVector = Icons.Default.AccountCircle,
            contentDescription = null,
            modifier = Modifier.size(100.dp),
            tint = if (avatar == null) Color.LightGray else Color.Green
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Biografía con operador Elvis
        Text(
            text = bioDisplay,
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Contador de seguidores con color dinámico
        Text(
            text = "Seguidores: $count",
            color = statusColor,
            style = MaterialTheme.typography.headlineSmall
        )
    }
}