package com.example.todoco.feature.ui.main

import com.example.todoco.data.api.ApiService
import com.example.todoco.data.domain.TodoRepository
import com.example.todoco.feature.model.BaseResponse
import com.example.todoco.feature.model.Todo
import com.example.todoco.feature.model.TodoRequest
import retrofit2.Response
import javax.inject.Inject

class TodoRepositoryImpl @Inject constructor(private val apiService: ApiService) : TodoRepository {
    override suspend fun getTodos(): Response<BaseResponse<List<Todo>>> {
       return apiService.getTodos()
    }

    override suspend fun addTodo(request: TodoRequest): Response<BaseResponse<Todo>> {
        return apiService.addTodo(request)
    }

    override suspend fun getTodoByGroupId(groupId: Long): Response<BaseResponse<List<Todo>>> {
        return apiService.getTodoByGroupId(groupId)
    }

    override suspend fun updateTodo(
        todoId: Long,
        request: TodoRequest
    ): Response<BaseResponse<Todo>> {
        return apiService.updateTodo(todoId, request)
    }

    override suspend fun deleteTodo(todoId: Long): Response<Boolean> {
        return apiService.deleteTodo(todoId)
    }

    override suspend fun setCheckStateTodo(
        todoId: Long,
        completed: Boolean
    ): Response<Boolean> {
        return apiService.setCheckStateTodo(todoId, completed)
    }
}