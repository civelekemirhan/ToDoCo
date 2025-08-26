package com.example.todoco.feature.ui.auth.login


data class LoginState(
    val username: String="",
    val password: String="",
    val rememberMe: Boolean=false,
)