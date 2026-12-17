package com.example.task5

import android.os.Bundle

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel

import com.example.task5.data.local.TodoJsonDataSource
import com.example.task5.data.repository.TodoRepositoryImpl

import com.example.task5.domain.usecase.GetTodosUseCase
import com.example.task5.domain.usecase.ToggleTodoUseCase

import com.example.task5.presentation.viewmodel.TodoViewModel
import com.example.task5.presentation.viewmodel.TodoViewModelFactory

import com.example.task5.navigation.TodoNavigation

import com.example.task5.ui.theme.Task5Theme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // DATA LAYER

        val dataSource = TodoJsonDataSource(
            applicationContext
        )

        val repository = TodoRepositoryImpl(
            dataSource
        )

        // DOMAIN LAYER

        val getTodosUseCase = GetTodosUseCase(
            repository
        )

        val toggleTodoUseCase = ToggleTodoUseCase(
            repository
        )

        // VIEWMODEL FACTORY

        val factory = TodoViewModelFactory(
            getTodosUseCase,
            toggleTodoUseCase
        )

        // PRESENTATION LAYER

        setContent {

            Task5Theme {

                val todoViewModel: TodoViewModel = viewModel(
                    factory = factory
                )

                TodoNavigation(
                    viewModel = todoViewModel
                )
            }
        }
    }
}