package com.pinto.todosuper.features.todosuper.data.repositories

import com.pinto.todosuper.core.network.TodoistAPI
import com.pinto.todosuper.features.todosuper.data.datasources.remote.mapper.toDomain
import com.pinto.todosuper.features.todosuper.data.datasources.remote.model.TaskDto
import com.pinto.todosuper.features.todosuper.domain.entities.Task
import com.pinto.todosuper.features.todosuper.domain.repositories.TaskRepository

class TaskRepositoryImpl(
    private val api: TodoistAPI
) : TaskRepository {

    override suspend fun getTasks(): Result<List<Task>> {
        return try {
            val response = api.getTasks()
            // A diferencia de R&M, Todoist devuelve la lista directa, no dentro de "results"
            Result.success(response.map { it.toDomain() })
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun addTask(title: String, description: String, priority: Int): Result<Task> {
        return try {
            // Creamos el DTO temporal para enviar a la API
            val taskDto = TaskDto(
                id = "", // La API generará el ID real
                content = title,
                description = description,
                isCompleted = false,
                priority = priority
            )
            val response = api.createTask(taskDto)
            Result.success(response.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun toggleTaskStatus(id: String, isCompleted: Boolean): Result<Unit> {
        return try {
            if (isCompleted) {
                api.closeTask(id)
            } else {
                api.reopenTask(id)
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteTask(id: String): Result<Unit> {
        return try {
            api.deleteTask(id)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}