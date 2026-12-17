package com.example.task5.domain.repository

import com.example.task5.domain.model.TodoItem

interface TodoRepository {

    suspend fun getTodos(): List<TodoItem>

    suspend fun toggleTodo(id: Int)
}