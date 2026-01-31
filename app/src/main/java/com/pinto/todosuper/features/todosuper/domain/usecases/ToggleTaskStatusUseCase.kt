package com.pinto.todosuper.features.todosuper.domain.usecases

import com.pinto.todosuper.features.todosuper.domain.repositories.TaskRepository

class ToggleTaskStatusUseCase(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(id: String, isCompleted: Boolean): Result<Unit> {
        return repository.toggleTaskStatus(id, isCompleted)
    }
}