package com.example.practicaiicompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.practicaiicompose.ui.theme.PracticaIIComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PracticaIIComposeTheme {
                val navController = rememberNavController()
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = { BottomBar(navController) }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "form",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("form") {
                            FormScreen(navController = navController)
                        }
                        composable("summary?name={name}&age={age}") { backStackEntry ->
                            val name = backStackEntry.arguments?.getString("name") ?: "N/A"
                            val age = backStackEntry.arguments?.getString("age") ?: "N/A"
                            SummaryScreen(name = name, age = age)
                        }
                    }
                }
            }
        }
    }
}
