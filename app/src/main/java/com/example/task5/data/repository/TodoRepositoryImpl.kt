package com.example.task5.data.repository

import com.example.task5.data.local.TodoJsonDataSource
import com.example.task5.data.model.toDomain
import com.example.task5.domain.model.TodoItem
import com.example.task5.domain.repository.TodoRepository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TodoRepositoryImpl(
    private val dataSource: TodoJsonDataSource
) : TodoRepository {

    private var todos: List<TodoItem>? = null

    override suspend fun getTodos(): List<TodoItem> {

        if (todos == null) {

            todos = withContext(Dispatchers.IO) {
                dataSource.getTodos().map { it.toDomain() }
            }
        }

        return todos.orEmpty()
    }

    override suspend fun toggleTodo(id: Int) {

        val currentTodos = todos ?: getTodos()

        todos = currentTodos.map { todo ->

            if (todo.id == id) {
                todo.copy(
                    isCompleted = !todo.isCompleted
                )
            } else {
                todo
            }
        }
    }
}