package com.example.pdm0126.lab3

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
import com.example.pdm0126.lab3.ui.screens.HomeScreen
import com.example.pdm0126.lab3.ui.screens.NamesListScreen
import com.example.pdm0126.lab3.ui.screens.SensorScreen
import com.example.pdm0126.lab3.ui.theme.Lab3Theme
import kotlinx.serialization.Serializable

@Serializable
object HomeScreenRoute

@Serializable
object NamesListScreenRoute

@Serializable
object SensorScreenRoute

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab3Theme {
                val navController = rememberNavController()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = HomeScreenRoute,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable<HomeScreenRoute> {
                            HomeScreen(
                                onNavigateToNames = {
                                    navController.navigate(NamesListScreenRoute)
                                },
                                onNavigateToSensors = {
                                    navController.navigate(SensorScreenRoute)
                                }
                            )
                        }

                        composable<NamesListScreenRoute> {
                            NamesListScreen(
                                onNavigateBack = {
                                    navController.popBackStack()
                                }
                            )
                        }

                        composable<SensorScreenRoute> {
                            SensorScreen(
                                onNavigateBack = {
                                    navController.popBackStack()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}