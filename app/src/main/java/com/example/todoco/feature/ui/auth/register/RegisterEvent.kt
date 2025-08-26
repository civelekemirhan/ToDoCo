package com.example.todoco.feature.ui.auth.register

import com.example.todoco.feature.model.GenderType

sealed class RegisterEvent {

    data class UsernameChanged(val username: String) : RegisterEvent()
    data class PasswordChanged(val password: String) : RegisterEvent()
    data class ConfirmPasswordChanged(val confirmPassword: String) : RegisterEvent()
    data class FirstNameChanged(val firstName: String) : RegisterEvent()
    data class LastNameChanged(val lastName: String) : RegisterEvent()
    data class GenderTypeChanged(val genderType: GenderType) : RegisterEvent()
    data object Register : RegisterEvent()


}