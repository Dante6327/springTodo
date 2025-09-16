package com.example.todos.presentation.dto

data class TodoRequest(
    val title: String,
    val items: List<TodoItemRequest>
)
