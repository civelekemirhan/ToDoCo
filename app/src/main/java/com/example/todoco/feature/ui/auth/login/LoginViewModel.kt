package com.example.todoco.feature.ui.auth.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoco.data.datastore.TokenDataStore
import com.example.todoco.data.domain.LoginRepository
import com.example.todoco.feature.model.AuthRequest
import com.example.todoco.feature.model.RefreshTokenRequest
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val repository: LoginRepository,
    private val tokenDataStore: TokenDataStore
) : ViewModel() {

    private val _loginState = MutableStateFlow(LoginState())
    val loginState = _loginState
        .map { it }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), LoginState())

    private val _loginResult = MutableStateFlow<LoginResult>(LoginResult.Idle)
    val loginResult = _loginResult

    fun onEvent(event: LoginEvent) {
        when (event) {
            is LoginEvent.UsernameChanged -> _loginState.update { it.copy(username = event.username) }
            is LoginEvent.PasswordChanged -> _loginState.update { it.copy(password = event.password) }
            is LoginEvent.RememberMeChanged -> _loginState.update { it.copy(rememberMe = event.rememberMe) }
            LoginEvent.Login -> login()
        }
    }

    private fun login() {
        val loginRequest = AuthRequest(
            username = _loginState.value.username,
            password = _loginState.value.password
        )

        viewModelScope.launch {
            _loginResult.value = LoginResult.Loading

            try {
                val response = repository.authenticate(loginRequest)

                if (response.isSuccessful) {
                    val body = response.body()
                    if (body != null && body.payload != null) {
                        tokenDataStore.saveTokens(
                            access = body.payload.accessToken,
                            refresh = body.payload.refreshToken,
                            remember = _loginState.value.rememberMe
                        )

                        _loginResult.value = LoginResult.Success(body.payload)
                        clearLoginState()
                    } else {
                        _loginResult.value = LoginResult.Error("Sunucudan boş cevap geldi")
                    }
                } else {
                    val errorJson = response.errorBody()?.string()
                    val errorMessage = try {
                        val json = Json.parseToJsonElement(errorJson!!)
                        json.jsonObject["errorMessage"]?.jsonObject
                            ?.get("exception")?.jsonObject
                            ?.get("message")?.jsonPrimitive?.content
                            ?: "Bilinmeyen hata"
                    } catch (e: Exception) {
                        "Bilinmeyen hata"
                    }
                    _loginResult.value = LoginResult.Error(errorMessage)
                }
            } catch (e: Exception) {
                _loginResult.value = LoginResult.Error(e.message ?: "İnternet hatası")
            }
        }
    }

    private fun clearLoginState() {
        _loginState.update {
            it.copy(
                username = "",
                password = ""
            )
        }
    }


    fun setIdle() {
        _loginResult.value = LoginResult.Idle
    }
}
