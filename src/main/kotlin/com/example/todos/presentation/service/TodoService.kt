package com.example.todos.presentation.service

import com.example.todos.domain.entity.Todo
import com.example.todos.domain.entity.TodoItem
import com.example.todos.domain.repository.TodoRepository
import com.example.todos.presentation.dto.TodoItemRequest
import com.example.todos.presentation.dto.TodoItemResponse
import com.example.todos.presentation.dto.TodoResponse
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class TodoService(
    private val todoRepository: TodoRepository
) {
    @Transactional
    fun createTodoWithItmes(title: String, items: List<TodoItemRequest>): Todo {
        val todo = Todo(title = title)

        items.forEach { item ->
            val item = TodoItem(content = item.content, todo = todo)
            todo.items.add(item)
        }

        return todoRepository.save(todo)
    }

    fun getTodos(): List<TodoResponse> {
        return todoRepository.findAll().map {todo -> TodoResponse(
            id = todo.id!!,
            title = todo.title,
            items = todo.items.map {item -> TodoItemResponse(item.id!!, item.content, item.done) }
        )}
    }
}