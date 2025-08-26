package com.example.todoco.data.domain

import com.example.todoco.feature.model.AuthRequest
import com.example.todoco.feature.model.AuthResponse
import com.example.todoco.feature.model.RefreshTokenRequest
import com.example.todoco.feature.model.BaseResponse
import retrofit2.Response
import retrofit2.http.Body

interface LoginRepository {

    suspend fun authenticate(@Body request: AuthRequest): Response<BaseResponse<AuthResponse>>

    suspend fun refreshToken(@Body request: RefreshTokenRequest): Response<BaseResponse<AuthResponse>>

}