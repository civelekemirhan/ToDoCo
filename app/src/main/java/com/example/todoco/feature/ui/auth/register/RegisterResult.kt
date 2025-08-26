package com.example.todoco.feature.ui.auth.register

import com.example.todoco.feature.model.UserResponse

sealed class RegisterResult {
    object Idle : RegisterResult()
    object Loading : RegisterResult()
    data class Success(val user: UserResponse) : RegisterResult()
    data class Error(val message: String) : RegisterResult()
}