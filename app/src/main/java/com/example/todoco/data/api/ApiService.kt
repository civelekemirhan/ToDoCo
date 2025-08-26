package com.example.todoco.data.api

import com.example.todoco.feature.model.*
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {

    @POST("/register")
    suspend fun register(@Body request: RegisterRequest): Response<BaseResponse<UserResponse>>

    @POST("/authenticate")
    suspend fun authenticate(@Body request: AuthRequest): Response<BaseResponse<AuthResponse>>

    @POST("/refresh")
    suspend fun refreshToken(@Body request: RefreshTokenRequest): Response<BaseResponse<AuthResponse>>

    @GET("/api/todo/getTodos")
    suspend fun getTodos(): Response<BaseResponse<List<Todo>>>

    @POST("/api/todo/save")
    suspend fun addTodo(@Body request: TodoRequest): Response<BaseResponse<Todo>>

    @GET("/api/todo/getTodos/{groupId}")
    suspend fun getTodoByGroupId(@Path("groupId") groupId: Long): Response<BaseResponse<List<Todo>>>

    @PUT("/api/todo/updateTodo/{todoId}")
    suspend fun updateTodo(
        @Path("todoId") todoId: Long,
        @Body request: TodoRequest
    ): Response<BaseResponse<Todo>>

    @DELETE("/api/todo/delete/{todoId}")
    suspend fun deleteTodo(@Path("todoId") todoId: Long): Response<Boolean>

    @PUT("/api/todo/todoState/{todoId}/{completed}")
    suspend fun setCheckStateTodo(
        @Path("todoId") todoId: Long,
        @Path("completed") completed: Boolean
    ): Response<Boolean>


    @GET("/api/group/list")
    suspend fun getAllGroups(): Response<BaseResponse<List<Group>>>

    @POST("/api/group/save")
    suspend fun addGroup(@Body groupRequest: GroupRequest): Response<BaseResponse<Group>>

    @DELETE("/api/group/delete/{groupId}")
    suspend fun deleteGroup(@Path("groupId") groupId: Long): Response<Boolean>

    @PUT("/api/group/updateGroup/{groupId}")
    suspend fun updateGroup(
        @Path("groupId") groupId: Long,
        @Body groupRequest: GroupRequest
    ): Response<BaseResponse<Group>>

    @GET("/api/user/getInfo")
    suspend fun getUser(): Response<BaseResponse<UserResponse>>

    @PUT("/api/user/updateUser")
    suspend fun updateUser(@Body request: UserRequest): Response<BaseResponse<UserResponse>>

    @DELETE("/api/user/delete")
    suspend fun deleteUser(): Response<Boolean>

}
