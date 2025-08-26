package com.example.todoco.feature.ui.auth.login

sealed class LoginEvent {
    data class UsernameChanged(val username: String) : LoginEvent()
    data class PasswordChanged(val password: String) : LoginEvent()
    data class RememberMeChanged(val rememberMe: Boolean) : LoginEvent()
    data object Login : LoginEvent()
}