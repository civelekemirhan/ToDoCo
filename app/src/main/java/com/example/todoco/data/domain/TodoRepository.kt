package com.example.todoco.data.domain

import com.example.todoco.feature.model.Todo
import com.example.todoco.feature.model.TodoRequest
import com.example.todoco.feature.model.BaseResponse
import retrofit2.Response

interface TodoRepository {

    suspend fun getTodos(): Response<BaseResponse<List<Todo>>>

    suspend fun addTodo(request: TodoRequest): Response<BaseResponse<Todo>>

    suspend fun getTodoByGroupId(groupId: Long): Response<BaseResponse<List<Todo>>>

    suspend fun updateTodo(todoId: Long, request: TodoRequest): Response<BaseResponse<Todo>>

    suspend fun deleteTodo(todoId: Long): Response<Boolean>

    suspend fun setCheckStateTodo(todoId: Long, completed: Boolean): Response<Boolean>
}
