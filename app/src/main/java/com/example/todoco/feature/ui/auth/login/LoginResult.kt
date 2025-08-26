package com.example.todoco.feature.ui.auth.login

import com.example.todoco.feature.model.AuthResponse
import com.example.todoco.feature.model.UserResponse
import com.example.todoco.feature.ui.auth.register.RegisterResult

sealed class LoginResult {
    object Idle : LoginResult()
    object Loading : LoginResult()
    data class Success(val authResponse: AuthResponse) : LoginResult()
    data class Error(val message: String) : LoginResult()
}