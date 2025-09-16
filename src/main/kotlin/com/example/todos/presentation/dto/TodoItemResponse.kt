package com.example.todos.presentation.dto

data class TodoItemResponse(
    val id: Long,
    val content: String,
    val done: Boolean
)
