package com.pinto.todosuper

import android.app.Application
import com.pinto.todosuper.core.di.AppContainer

class TodoSuperApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        // Le pasamos 'this' (el contexto de la aplicación)
        container = com.pinto.todosuper.core.di.AppContainer(this)
    }
}