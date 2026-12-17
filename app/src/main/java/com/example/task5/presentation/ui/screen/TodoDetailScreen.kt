package com.example.task5.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import com.example.task5.domain.model.TodoItem

@Composable
fun TodoDetailScreen(
    todo: TodoItem?,
    isLoading: Boolean,
    onBack: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "Детали задачи",
            style = MaterialTheme.typography.headlineMedium
        )

        when {

            isLoading -> {

                CircularProgressIndicator()
            }

            todo == null -> {

                Text("Задача не найдена")
            }

            else -> {

                Text(
                    text = todo.title,
                    style = MaterialTheme.typography.titleLarge
                )

                Text(
                    text = todo.description,
                    style = MaterialTheme.typography.bodyLarge
                )

                Text(
                    text = if (todo.isCompleted) {
                        "Статус: Выполнена"
                    } else {
                        "Статус: Не выполнена"
                    },
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        Button(
            onClick = onBack
        ) {
            Text("Назад")
        }
    }
}