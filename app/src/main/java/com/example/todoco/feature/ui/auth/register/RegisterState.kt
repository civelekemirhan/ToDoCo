package com.example.todoco.feature.ui.auth.register

import com.example.todoco.feature.model.GenderType


data class RegisterState(
    val username: String="",
    val password: String="",
    val confirmPassword: String="",
    val firstName: String="",
    val lastName: String="",
    val genderType: GenderType=GenderType.MALE,
)