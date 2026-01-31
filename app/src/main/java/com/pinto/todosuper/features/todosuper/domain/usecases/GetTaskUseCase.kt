package com.pinto.todosuper.features.todosuper.domain.usecases

import com.pinto.todosuper.features.todosuper.domain.entities.Task
import com.pinto.todosuper.features.todosuper.domain.repositories.TaskRepository

class GetTaskUseCase(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(): Result<List<Task>> {
        val result = repository.getTasks()

        return result.map { tasks ->
            tasks.sortedByDescending { it.priority }
        }
    }
}