package com.pinto.todosuper.core.network

import com.pinto.todosuper.features.todosuper.data.datasources.remote.model.TaskDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface TodoistAPI {

    @GET("tasks")
    suspend fun getTasks(): List<TaskDto>

    @POST("tasks")
    suspend fun createTask(@Body task: TaskDto): TaskDto

    @POST("tasks/{id}/close")
    suspend fun closeTask(@Path("id") id: String): Response<Unit>

    @POST("tasks/{id}/reopen")
    suspend fun reopenTask(@Path("id") id: String): Response<Unit>

    @DELETE("tasks/{id}")
    suspend fun deleteTask(@Path("id") id: String): Response<Unit>
}