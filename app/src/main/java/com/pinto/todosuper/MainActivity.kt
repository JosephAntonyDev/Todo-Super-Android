package com.pinto.todosuper

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.pinto.todosuper.features.todosuper.di.TaskModule
import com.pinto.todosuper.features.todosuper.presentation.screens.TasksScreen
import com.pinto.todosuper.ui.theme.TodoSuperTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val app = application as TodoSuperApplication
        val appContainer = app.container

        val taskModule = TaskModule(appContainer)

        setContent {
            TodoSuperTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    Box(modifier = Modifier.padding(innerPadding)) {
                        TasksScreen(
                            factory = taskModule.provideTaskViewModelFactory()
                        )
                    }
                }
            }
        }
    }
}