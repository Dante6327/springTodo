package com.example.todos.domain.repository

import com.example.todos.domain.entity.TodoItem
import org.springframework.data.jpa.repository.JpaRepository

interface TodoItemRepository : JpaRepository<TodoItem, Long> {
}