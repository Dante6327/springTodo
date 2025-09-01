package com.example.todos.presentation.controller

import com.example.todos.presentation.dto.TodoDTO
import com.example.todos.presentation.service.PresentationService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api")
class TodoApiController(
    val presentationService: PresentationService
) {
    @GetMapping("/todos")
    fun getAllTodos(): List<TodoDTO> {
        return presentationService.getAllTodos()
    }
}