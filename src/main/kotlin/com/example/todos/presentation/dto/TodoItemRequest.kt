package com.example.todos.presentation.dto

data class TodoItemRequest(
    val content: String,
    val done: Boolean = false,
)
