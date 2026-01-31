package com.pinto.todosuper.features.todosuper.di

import com.pinto.todosuper.core.di.AppContainer
import com.pinto.todosuper.features.todosuper.domain.usecases.AddTaskUseCase
import com.pinto.todosuper.features.todosuper.domain.usecases.DeleteTaskUseCase
import com.pinto.todosuper.features.todosuper.domain.usecases.GetTaskUseCase
import com.pinto.todosuper.features.todosuper.domain.usecases.ToggleTaskStatusUseCase
import com.pinto.todosuper.features.todosuper.presentation.viewmodels.TaskViewModelFactory

class TaskModule(
    private val appContainer: AppContainer
) {

    private fun provideGetTaskUseCase(): GetTaskUseCase {
        return GetTaskUseCase(appContainer.taskRepository)
    }

    private fun provideAddTaskUseCase(): AddTaskUseCase {
        return AddTaskUseCase(appContainer.taskRepository)
    }

    private fun provideToggleTaskStatusUseCase(): ToggleTaskStatusUseCase {
        return ToggleTaskStatusUseCase(appContainer.taskRepository)
    }

    private fun provideDeleteTaskUseCase(): DeleteTaskUseCase {
        return DeleteTaskUseCase(appContainer.taskRepository)
    }

    fun provideTaskViewModelFactory(): TaskViewModelFactory {
        return TaskViewModelFactory(
            getTaskUseCase = provideGetTaskUseCase(),
            addTaskUseCase = provideAddTaskUseCase(),
            toggleTaskStatusUseCase = provideToggleTaskStatusUseCase(),
            deleteTaskUseCase = provideDeleteTaskUseCase()
        )
    }
}