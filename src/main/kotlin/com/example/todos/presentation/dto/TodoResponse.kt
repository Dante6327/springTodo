package com.example.todos.presentation.dto

data class TodoResponse(
    val id: Long,
    val title: String,
    val items: List<TodoItemResponse>
)
