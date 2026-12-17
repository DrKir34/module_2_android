package com.example.task5.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

import com.example.task5.presentation.viewmodel.TodoViewModel
import com.example.task5.presentation.ui.screen.TodoListScreen
import com.example.task5.presentation.ui.screen.TodoDetailScreen

@Composable
fun TodoNavigation(
    viewModel: TodoViewModel
) {

    val navController = rememberNavController()

    // Получаем актуальное состояние ViewModel
    val uiState by viewModel.uiState.collectAsState()

    NavHost(
        navController = navController,
        startDestination = "todo_list"
    ) {

        // Главный экран со списком задач
        composable("todo_list") {

            TodoListScreen(
                uiState = uiState,

                onTodoClick = { id ->
                    navController.navigate("todo_detail/$id")
                },

                onToggleTodo = { id ->
                    viewModel.toggleTodo(id)
                }
            )
        }

        // Экран подробной информации
        composable(
            route = "todo_detail/{todoId}",

            arguments = listOf(
                navArgument("todoId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val todoId = backStackEntry.arguments
                ?.getInt("todoId")

            val selectedTodo = uiState.todos.find {
                it.id == todoId
            }

            TodoDetailScreen(
                todo = selectedTodo,
                isLoading = uiState.isLoading,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}