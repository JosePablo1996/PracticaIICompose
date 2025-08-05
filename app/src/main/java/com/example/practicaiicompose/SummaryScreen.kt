package com.example.practicaiicompose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SummaryScreen(name: String, age: String) {
    // Usamos Column con fillMaxSize para que ocupe toda la pantalla
    // y lo centramos vertical y horizontalmente.
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Usamos una Surface para darle un estilo de tarjeta al resumen
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp),
            shape = RoundedCornerShape(16.dp),
            tonalElevation = 4.dp
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Título de la tarjeta
                Text(
                    text = "Resumen de Datos",
                    style = MaterialTheme.typography.titleLarge
                )
                // Mostramos el nombre y la edad con un estilo mejorado
                Text(
                    text = "Nombre: $name",
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = "Edad: $age",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}
