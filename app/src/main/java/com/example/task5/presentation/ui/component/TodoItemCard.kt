package com.example.task5.presentation.ui.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp

import com.example.task5.domain.model.TodoItem

@Composable
fun TodoItemCard(
    todo: TodoItem,
    onClick: (Int) -> Unit,
    onToggle: (Int) -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),

            verticalAlignment = Alignment.CenterVertically
        ) {

            Column(
                modifier = Modifier
                    .weight(1f)
                    .clickable {
                        onClick(todo.id)
                    }
            ) {

                Text(
                    text = todo.title,

                    style = MaterialTheme.typography.titleMedium,

                    textDecoration = if (todo.isCompleted) {
                        TextDecoration.LineThrough
                    } else {
                        TextDecoration.None
                    }
                )

                Text(
                    text = todo.description,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Checkbox(
                checked = todo.isCompleted,
                onCheckedChange = {
                    onToggle(todo.id)
                }
            )
        }
    }
}