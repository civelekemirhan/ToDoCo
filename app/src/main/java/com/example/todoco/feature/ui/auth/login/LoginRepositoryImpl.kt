package com.example.todoco.feature.ui.auth.login

import com.example.todoco.data.api.ApiService
import com.example.todoco.data.domain.LoginRepository
import com.example.todoco.feature.model.AuthRequest
import com.example.todoco.feature.model.AuthResponse
import com.example.todoco.feature.model.RefreshTokenRequest
import com.example.todoco.feature.model.BaseResponse
import retrofit2.Response
import javax.inject.Inject

class LoginRepositoryImpl @Inject constructor(private val apiService: ApiService) :
    LoginRepository {

    override suspend fun authenticate(request: AuthRequest): Response<BaseResponse<AuthResponse>> {
        return apiService.authenticate(request)
    }

    override suspend fun refreshToken(request: RefreshTokenRequest): Response<BaseResponse<AuthResponse>> {
        return apiService.refreshToken(request)
    }


}