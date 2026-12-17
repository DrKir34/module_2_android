package com.example.task5.domain.usecase

import com.example.task5.domain.model.TodoItem
import com.example.task5.domain.repository.TodoRepository

class GetTodosUseCase(
    private val repository: TodoRepository
) {

    suspend operator fun invoke(): List<TodoItem> {
        return repository.getTodos()
    }
}