package com.example.task5.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

import com.example.task5.domain.usecase.GetTodosUseCase
import com.example.task5.domain.usecase.ToggleTodoUseCase

class TodoViewModelFactory(
    private val getTodosUseCase: GetTodosUseCase,
    private val toggleTodoUseCase: ToggleTodoUseCase
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (modelClass.isAssignableFrom(TodoViewModel::class.java)) {

            @Suppress("UNCHECKED_CAST")
            return TodoViewModel(
                getTodosUseCase,
                toggleTodoUseCase
            ) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}