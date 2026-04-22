package com.example.danp_lab.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.danp_lab.ui.components.TarjetaBienvenida
import com.example.danp_lab.ui.components.BotonAccion
import com.example.danp_lab.ui.components.MensajeResultado

/**
 * PANTALLA PRINCIPAL - PantallaInicio
 *
 * Esta es la pantalla principal de la app. Muestra:
 * - Un componente reutilizable TarjetaBienvenida (contiene Título + Subtítulo)
 * - Un BotonAccion reutilizable
 * - Un MensajeResultado que aparece al presionar el botón
 *
 * Requirement 2: Interfaz con Título, Subtítulo, Botón y acción al presionar
 * Requirement 3: Usa componentes reutilizables (TarjetaBienvenida, BotonAccion, MensajeResultado)
 */
@Composable
fun PantallaInicio(modifier: Modifier = Modifier) {

    // Estado que controla si el mensaje es visible
    var mostrarMensaje by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // Componente reutilizable: TarjetaBienvenida
        // Contiene Título + Subtítulo internamente
        TarjetaBienvenida(
            titulo = "Laboratorio 01",
            subtitulo = "Introducción a Jetpack Compose"
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Componente reutilizable: BotonAccion
        BotonAccion(
            texto = "¡Presióname!",
            onClick = { mostrarMensaje = true }
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Componente reutilizable: MensajeResultado (solo visible si mostrarMensaje = true)
        if (mostrarMensaje) {
            MensajeResultado(
                mensaje = "¡Hola! El botón fue presionado correctamente."
            )
        }
    }
}
