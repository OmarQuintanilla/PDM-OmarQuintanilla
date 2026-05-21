package com.example.pdm0126.labo4.navigation

import kotlinx.serialization.Serializable
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.pdm0126.labo4.screen.TaskListScreen
import com.example.pdm0126.labo4.screen.TaskViewModel

// uso object porque como solo es una pantalla, solo necesito una instancia
@Serializable
object TaskListRoute : NavKey

@Composable
fun AppNavigation() {
    val backStack = rememberNavBackStack(TaskListRoute)
    val viewModel: TaskViewModel = viewModel()

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<TaskListRoute> {
                TaskListScreen(viewModel = viewModel)
            }
        }
    )
}