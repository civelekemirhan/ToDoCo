package com.example.todoco.data.domain

import com.example.todoco.feature.model.BaseResponse
import com.example.todoco.feature.model.RegisterRequest
import com.example.todoco.feature.model.UserRequest
import com.example.todoco.feature.model.UserResponse
import retrofit2.Response

interface UserRepository {

    suspend fun getUser(): Response<BaseResponse<UserResponse>>

    suspend fun updateUser(request: UserRequest): Response<BaseResponse<UserResponse>>

    suspend fun deleteUser(): Response<Boolean>

}