package com.example.task5.domain.usecase

import com.example.task5.domain.repository.TodoRepository

class ToggleTodoUseCase(
    private val repository: TodoRepository
) {

    suspend operator fun invoke(id: Int) {
        repository.toggleTodo(id)
    }
}