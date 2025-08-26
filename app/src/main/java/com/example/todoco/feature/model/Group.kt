package com.example.todoco.feature.model

import kotlinx.serialization.Serializable

@Serializable
data class Group (
    val id: Long,
    val createTime: String,
    val groupName: String
)