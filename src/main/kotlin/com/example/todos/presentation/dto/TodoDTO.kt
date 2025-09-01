package com.example.todos.presentation.dto

import com.example.todos.domain.entity.Todo

data class TodoDTO(
    val title: String,
    val description: String,
    val done: Boolean
) {
    constructor(todo:Todo) : this(
        title = todo.title,
        description = todo.description,
        done = todo.done
    )
}
