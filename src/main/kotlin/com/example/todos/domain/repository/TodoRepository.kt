package com.example.todos.domain.repository

import com.example.todos.domain.entity.Todo
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface TodoRepository : JpaRepository<Todo, Long> {

    fun findAllByDone(isDone: Boolean): List<Todo>
}