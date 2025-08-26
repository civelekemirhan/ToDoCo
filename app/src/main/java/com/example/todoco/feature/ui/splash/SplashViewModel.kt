package com.example.todoco.feature.ui.splash

import android.util.Log
import androidx.lifecycle.ViewModel
import com.example.todoco.data.datastore.TokenDataStore
import com.example.todoco.data.domain.LoginRepository
import com.example.todoco.feature.model.RefreshTokenRequest
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val tokenDataStore: TokenDataStore,
    private val repository: LoginRepository
) : ViewModel() {

    suspend fun checkToken(): Boolean {
        val access = tokenDataStore.accessToken.firstOrNull()
        val refresh = tokenDataStore.refreshToken.firstOrNull()
        val remember = tokenDataStore.rememberMe.firstOrNull() ?: false
        val timestamp = tokenDataStore.tokenTimestamp.firstOrNull() ?: 0L

        val now = System.currentTimeMillis()
        val accessValid = (now - timestamp) < 2 * 60 * 60 * 1000 // 2 saat

        return when {
            remember && access != null && accessValid -> {
                true
            }

            remember && refresh != null -> {
                try {
                    val response = repository.refreshToken(
                        RefreshTokenRequest(refreshToken = refresh)
                    )

                    if (response.isSuccessful) {
                        val body = response.body()
                        if (body?.payload != null) {
                            tokenDataStore.saveTokens(
                                access = body.payload.accessToken,
                                refresh = body.payload.refreshToken,
                                remember = true
                            )
                            true
                        } else {
                            Log.d("Splash", "Sunucudan boş cevap geldi")
                            tokenDataStore.clearAllTokens()
                            false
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

                        Log.d("Splash", "Refresh başarısız: $errorMessage")
                        tokenDataStore.clearAllTokens()
                        false
                    }
                } catch (e: Exception) {
                    Log.d("Splash", "Refresh hata: ${e.message}")
                    tokenDataStore.clearAllTokens()
                    false
                }
            }

            else -> {
                tokenDataStore.clearAllTokens()
                false
            }
        }
    }
}

