package com.example.todoco.feature.model

import kotlinx.serialization.Serializable

@Serializable
data class ApiError(
    val status: Int,
    val exception: ExceptionDetail
)