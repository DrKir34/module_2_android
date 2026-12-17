package com.example.task5.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import com.example.task5.presentation.viewmodel.TodoUiState
import com.example.task5.presentation.ui.component.TodoItemCard

@Composable
fun TodoListScreen(
    uiState: TodoUiState,
    onTodoClick: (Int) -> Unit,
    onToggleTodo: (Int) -> Unit
) {

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        Text(
            text = "Список задач",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(16.dp)
        )

        when {

            uiState.isLoading -> {

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            uiState.error != null -> {

                Text(
                    text = uiState.error,
                    modifier = Modifier.padding(16.dp)
                )
            }

            else -> {

                LazyColumn(
                    modifier = Modifier.fillMaxSize()
                ) {

                    items(
                        items = uiState.todos,
                        key = { it.id }
                    ) { todo ->

                        TodoItemCard(
                            todo = todo,
                            onClick = onTodoClick,
                            onToggle = onToggleTodo
                        )
                    }
                }
            }
        }
    }
}