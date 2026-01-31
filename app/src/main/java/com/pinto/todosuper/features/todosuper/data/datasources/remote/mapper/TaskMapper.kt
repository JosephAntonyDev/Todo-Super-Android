package com.pinto.todosuper.features.todosuper.data.datasources.remote.mapper

import com.pinto.todosuper.features.todosuper.data.datasources.remote.model.TaskDto
import com.pinto.todosuper.features.todosuper.domain.entities.Task

fun TaskDto.toDomain(): Task {
    return Task(
        id = id,
        title = content,
        description = description ?: "",
        isCompleted = isCompleted,
        priority = priority
    )
}