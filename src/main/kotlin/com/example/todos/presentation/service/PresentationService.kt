package com.example.todos.presentation.service

import com.example.todos.presentation.dto.TodoDTO
import com.example.todos.presentation.repository.PresentationRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class PresentationService(
    private val presentationRepository: PresentationRepository,
    repository: PresentationRepository
) {
    @Transactional(readOnly = true)
    fun getAllTodos() :List<TodoDTO> {
        val todos = presentationRepository.getAllTodos()
        return todos.map { TodoDTO(it) }
    }
}