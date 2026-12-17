package com.example.task5.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.example.task5.domain.model.TodoItem
import com.example.task5.domain.usecase.GetTodosUseCase
import com.example.task5.domain.usecase.ToggleTodoUseCase

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class TodoUiState(
    val todos: List<TodoItem> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null
)

class TodoViewModel(
    private val getTodosUseCase: GetTodosUseCase,
    private val toggleTodoUseCase: ToggleTodoUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(TodoUiState())

    val uiState = _uiState.asStateFlow()

    init {
        loadTodos()
    }

    private fun loadTodos() {

        viewModelScope.launch {

            try {

                val todos = getTodosUseCase()

                _uiState.value = TodoUiState(
                    todos = todos,
                    isLoading = false
                )

            } catch (e: Exception) {

                _uiState.value = TodoUiState(
                    isLoading = false,
                    error = e.message ?: "Не удалось загрузить задачи"
                )
            }
        }
    }

    fun toggleTodo(id: Int) {

        viewModelScope.launch {

            try {

                toggleTodoUseCase(id)

                val updatedTodos = getTodosUseCase()

                _uiState.value = _uiState.value.copy(
                    todos = updatedTodos,
                    error = null
                )

            } catch (e: Exception) {

                _uiState.value = _uiState.value.copy(
                    error = e.message ?: "Не удалось изменить задачу"
                )
            }
        }
    }
}