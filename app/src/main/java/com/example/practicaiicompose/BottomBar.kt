package com.example.practicaiicompose

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.painterResource // Se necesita para usar los recursos de drawable
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState

@Composable
fun BottomBar(navController: NavController) {
    // Lista de items para la barra de navegación.
    // La clave del mapa es la ruta de navegación, el valor es el texto a mostrar.
    val items = listOf(
        "form" to "Formulario",
        "summary?name={name}&age={age}" to "Resumen"
    )
    NavigationBar {
        // Obtenemos el backstack actual para saber en qué ruta estamos
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route

        // Iteramos a través de los items para crear cada elemento de la barra de navegación
        items.forEach { (route, label) ->
            NavigationBarItem(
                label = { Text(label) },
                icon = {
                    // Puedes añadir tus propios iconos aquí
                    // Por ahora, usamos un placeholder. Si tienes íconos de recursos, úsalos aquí
                    // Icon(painter = painterResource(id = R.drawable.ic_form), contentDescription = label)
                },
                selected = currentRoute == route,
                onClick = {
                    // Navegamos a la ruta seleccionada
                    navController.navigate(route) {
                        // Evita que se agreguen múltiples copias de la misma pantalla al backstack
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true
                        }
                        // Evita crear múltiples instancias del mismo destino cuando se vuelve a seleccionar
                        launchSingleTop = true
                        // Restaura el estado guardado al volver a seleccionar un item
                        restoreState = true
                    }
                }
            )
        }
    }
}
