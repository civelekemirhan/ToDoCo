package com.example.todoco.feature.model

import kotlinx.serialization.Serializable

@Serializable
data class BaseResponse<T>(
    val status: Int,
    val payload: T?,
    val errorMessage: ApiError?
)