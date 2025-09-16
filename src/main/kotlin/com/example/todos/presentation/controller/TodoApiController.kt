package com.example.todos.presentation.controller

import com.example.todos.presentation.dto.TodoRequest
import com.example.todos.presentation.service.TodoService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

data class TodoCreateRequest(val title: String, val items: List<String>)

@RestController
@RequestMapping("/todos")
class TodoApiController(
    private val todoService: TodoService
) {
    @PostMapping
    fun create(@RequestBody req: TodoRequest) {
        todoService.createTodoWithItmes(req.title, req.items)
    }

    @GetMapping
    fun list() = todoService.getTodos()
}