package com.example.todoco.feature.ui.auth.register

import com.example.todoco.data.api.ApiService
import com.example.todoco.data.domain.RegisterRepository
import com.example.todoco.feature.model.BaseResponse
import com.example.todoco.feature.model.RegisterRequest
import com.example.todoco.feature.model.UserResponse
import retrofit2.Response
import javax.inject.Inject

class RegisterRepositoryImpl @Inject constructor(private val apiService: ApiService) : RegisterRepository {
    override suspend fun register(request: RegisterRequest): Response<BaseResponse<UserResponse>> {
       return apiService.register(request)
    }


}