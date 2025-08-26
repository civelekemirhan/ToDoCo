package com.example.todoco.feature.model

data class UserRequest(
    val username: String,
    val password: String,
    val firstName: String,
    val lastName: String,
    val genderType: GenderType
)