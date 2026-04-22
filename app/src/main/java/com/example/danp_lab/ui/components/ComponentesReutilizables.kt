package com.example.danp_lab.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * =============================================
 * COMPONENTES REUTILIZABLES - Requirement 3
 * =============================================
 *
 * Este archivo contiene 3 Composables reutilizables:
 *
 *  1. TarjetaBienvenida  → Muestra Título + Subtítulo dentro de una Card
 *  2. BotonAccion        → Botón configurable con texto y acción
 *  3. MensajeResultado   → Mensaje destacado que aparece al presionar el botón
 *
 * Cada uno recibe parámetros para ser flexible y reutilizable en
 * cualquier parte de la app.
 */

// ─────────────────────────────────────────────
// COMPONENTE 1: TarjetaBienvenida
// Contiene: Título (h1) + Subtítulo (h2)
// ─────────────────────────────────────────────
@Composable
fun TarjetaBienvenida(
    titulo: String,
    subtitulo: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // TÍTULO
            Text(
                text = titulo,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            // SUBTÍTULO
            Text(
                text = subtitulo,
                fontSize = 16.sp,
                fontWeight = FontWeight.Normal,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.75f),
                textAlign = TextAlign.Center
            )
        }
    }
}

// ─────────────────────────────────────────────
// COMPONENTE 2: BotonAccion
// Botón reutilizable con texto y lambda onClick
// ─────────────────────────────────────────────
@Composable
fun BotonAccion(
    texto: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary
        )
    ) {
        Text(
            text = texto,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

// ─────────────────────────────────────────────
// COMPONENTE 3: MensajeResultado
// Aparece después de presionar el botón
// ─────────────────────────────────────────────
@Composable
fun MensajeResultado(
    mensaje: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "✓",
                fontSize = 20.sp,
                color = MaterialTheme.colorScheme.onSecondaryContainer,
                modifier = Modifier.padding(end = 12.dp)
            )
            Text(
                text = mensaje,
                fontSize = 15.sp,
                color = MaterialTheme.colorScheme.onSecondaryContainer,
                fontWeight = FontWeight.Medium
            )
        }
    }
}
