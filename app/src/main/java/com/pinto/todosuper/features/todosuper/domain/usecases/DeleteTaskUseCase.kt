package com.pinto.todosuper.features.todosuper.domain.usecases

import com.pinto.todosuper.features.todosuper.domain.repositories.TaskRepository

class DeleteTaskUseCase(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(id: String): Result<Unit> {
        return repository.deleteTask(id)
    }
}