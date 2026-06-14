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

@Serializable
object TaskListRoute : NavKey

@Composable
fun AppNavigation() {
    val backStack = rememberNavBackStack(TaskListRoute)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<TaskListRoute> {
                val viewModel: TaskViewModel = viewModel(factory = TaskViewModel.Factory)
                TaskListScreen(viewModel = viewModel)
            }
        }
    )
}