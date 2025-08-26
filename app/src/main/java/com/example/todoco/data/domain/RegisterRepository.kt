package com.example.todoco.data.domain

import com.example.todoco.feature.model.BaseResponse
import com.example.todoco.feature.model.RegisterRequest
import com.example.todoco.feature.model.UserResponse
import retrofit2.Response


interface RegisterRepository {

    suspend fun register(request: RegisterRequest): Response<BaseResponse<UserResponse>>

}