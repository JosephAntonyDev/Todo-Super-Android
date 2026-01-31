package com.pinto.todosuper.features.todosuper.presentation.screens

import com.pinto.todosuper.features.todosuper.domain.entities.Task

data class TaskUiState(
    val isLoading: Boolean = false,
    val tasks: List<Task> = emptyList(),
    val error: String? = null,
    val isRefreshing: Boolean = false
)