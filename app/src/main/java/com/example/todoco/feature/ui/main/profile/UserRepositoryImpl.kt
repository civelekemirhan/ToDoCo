package com.example.todoco.feature.ui.main.profile

import com.example.todoco.data.api.ApiService
import com.example.todoco.data.domain.UserRepository
import com.example.todoco.feature.model.BaseResponse
import com.example.todoco.feature.model.UserRequest
import com.example.todoco.feature.model.UserResponse
import retrofit2.Response
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(private val apiService: ApiService) :UserRepository {
    override suspend fun getUser(): Response<BaseResponse<UserResponse>> {
        return apiService.getUser()
    }

    override suspend fun updateUser(request: UserRequest): Response<BaseResponse<UserResponse>> {
        return apiService.updateUser(request)
    }

    override suspend fun deleteUser(): Response<Boolean> {
        return apiService.deleteUser()
    }
}