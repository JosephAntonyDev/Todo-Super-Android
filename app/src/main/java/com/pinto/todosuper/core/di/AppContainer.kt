package com.pinto.todosuper.core.di

import android.content.Context
import com.pinto.todosuper.BuildConfig
import com.pinto.todosuper.core.network.TodoistAPI
import com.pinto.todosuper.features.todosuper.data.repositories.TaskRepositoryImpl
import com.pinto.todosuper.features.todosuper.domain.repositories.TaskRepository
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AppContainer(context: Context) {

    // Configuración del cliente para inyectar la API KEY de forma segura
    private val client = OkHttpClient.Builder().addInterceptor { chain ->
        val request = chain.request().newBuilder()
            .addHeader("Authorization", "Bearer ${BuildConfig.TODOIST_API_KEY}")
            .build()
        chain.proceed(request)
    }.build()

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BuildConfig.BASE_URL)
        .client(client) // <--- ¡Crucial! Aquí conectamos tu seguridad
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val todoistAPI: TodoistAPI by lazy {
        retrofit.create(TodoistAPI::class.java)
    }

    val taskRepository: TaskRepository by lazy {
        TaskRepositoryImpl(todoistAPI)
    }
}