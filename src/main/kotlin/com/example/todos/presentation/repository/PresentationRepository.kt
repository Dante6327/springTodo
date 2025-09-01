package com.example.todos.presentation.repository

import com.example.todos.domain.entity.Todo
import com.example.todos.domain.repository.TodoRepository
import org.springframework.stereotype.Repository

@Repository
class PresentationRepository(
    private val todoRepository: TodoRepository
) {
    fun getAllTodos() : List<Todo> {
        return todoRepository.findAll()
    }

    fun getDoneTodos(isDone: Boolean): List<Todo> {
        return todoRepository.findAllByDone(isDone)
    }
}