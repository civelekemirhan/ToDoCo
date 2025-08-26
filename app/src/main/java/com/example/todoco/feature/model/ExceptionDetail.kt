package com.example.todoco.feature.model

import kotlinx.serialization.Serializable

@Serializable
data class ExceptionDetail(
    val path: String,
    val createTime: String,
    val hostName: String,
    val message: String
)
