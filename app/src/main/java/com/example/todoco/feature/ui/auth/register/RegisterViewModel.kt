package com.example.todoco.feature.ui.auth.register

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoco.data.domain.RegisterRepository
import com.example.todoco.feature.model.GenderType
import com.example.todoco.feature.model.RegisterRequest
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val repository: RegisterRepository
) : ViewModel() {

    private val _registerState = MutableStateFlow(RegisterState())
    val registerState = _registerState
        .map { it }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), RegisterState())

    private val _registerResult = MutableStateFlow<RegisterResult>(RegisterResult.Idle)
    val registerResult = _registerResult

    fun onEvent(event: RegisterEvent) {
        when (event) {
            is RegisterEvent.ConfirmPasswordChanged -> _registerState.update {
                it.copy(confirmPassword = event.confirmPassword)
            }

            is RegisterEvent.FirstNameChanged -> _registerState.update {
                it.copy(firstName = event.firstName)
            }

            is RegisterEvent.GenderTypeChanged -> _registerState.update {
                it.copy(genderType = event.genderType)
            }

            is RegisterEvent.LastNameChanged -> _registerState.update {
                it.copy(lastName = event.lastName)
            }

            is RegisterEvent.PasswordChanged -> _registerState.update {
                it.copy(password = event.password)
            }

            is RegisterEvent.UsernameChanged -> _registerState.update {
                it.copy(username = event.username)
            }

            RegisterEvent.Register -> registerUser()
        }
    }

    private fun registerUser() {
        val registerRequest = RegisterRequest(
            username = _registerState.value.username,
            password = _registerState.value.password,
            confirmPassword = _registerState.value.confirmPassword,
            firstName = _registerState.value.firstName,
            lastName = _registerState.value.lastName,
            genderType = _registerState.value.genderType
        )

        viewModelScope.launch {
            _registerResult.value = RegisterResult.Loading
            try {
                val response = repository.register(registerRequest)

                if (response.isSuccessful) {
                    val body = response.body()
                    if (body != null) {
                        _registerResult.value = RegisterResult.Success(body.payload!!)
                        _registerState.update {
                            it.copy(
                                username = "",
                                password = "",
                                confirmPassword = "",
                                firstName = "",
                                lastName = "",
                                genderType = GenderType.MALE
                            )
                        }
                    } else {
                        _registerResult.value = RegisterResult.Error("Sunucudan boş cevap geldi")
                    }
                } else {
                    val errorJson = response.errorBody()?.string()
                    val errorMessage = try {
                        val json = kotlinx.serialization.json.Json.parseToJsonElement(errorJson!!)
                        json.jsonObject["errorMessage"]?.jsonObject
                            ?.get("exception")?.jsonObject
                            ?.get("message")?.jsonPrimitive?.content
                            ?: "Bilinmeyen hata"
                    } catch (e: Exception) {
                        "Bilinmeyen hata"
                    }
                    _registerResult.value = RegisterResult.Error(errorMessage)

                }

            } catch (e: Exception) {
                _registerResult.value = RegisterResult.Error(e.message ?: "İnternet hatası")
            }
        }
    }

    fun setIdle(){
        _registerResult.value = RegisterResult.Idle
    }

}

