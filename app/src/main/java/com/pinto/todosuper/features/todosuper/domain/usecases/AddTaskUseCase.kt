package com.pinto.todosuper.features.todosuper.domain.usecases

import com.pinto.todosuper.features.todosuper.domain.entities.Task
import com.pinto.todosuper.features.todosuper.domain.repositories.TaskRepository

class AddTaskUseCase(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(title: String, description: String, priority: Int): Result<Task> {
        // Regla de Negocio: No permitir tareas vacías
        if (title.isBlank()) {
            return Result.failure(Exception("La tarea debe tener un título"))
        }

        return repository.addTask(title, description, priority)
    }
}