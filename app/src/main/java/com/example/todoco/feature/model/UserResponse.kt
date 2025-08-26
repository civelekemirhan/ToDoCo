package com.example.todoco.feature.model

import kotlinx.serialization.Serializable

@Serializable
data class UserResponse(
    val id: Long,
    val username: String,
    val firstName: String,
    val lastName: String,
    val genderType: GenderType,
    val createTime: String,
    val todos: List<Todo>?
)