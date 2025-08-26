package com.example.todoco.data.datastore

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "auth_prefs")


class TokenDataStore(private val context: Context) {

    companion object {
        val ACCESS_TOKEN = stringPreferencesKey("access_token")
        val REFRESH_TOKEN = stringPreferencesKey("refresh_token")
        val REMEMBER_ME = booleanPreferencesKey("remember_me")
        val TOKEN_TIMESTAMP = longPreferencesKey("token_timestamp") // login zamanı
    }

    val accessToken: Flow<String?> = context.dataStore.data
        .map { preferences -> preferences[ACCESS_TOKEN] }

    val refreshToken: Flow<String?> = context.dataStore.data
        .map { preferences -> preferences[REFRESH_TOKEN] }

    val rememberMe: Flow<Boolean> = context.dataStore.data
        .map { preferences -> preferences[REMEMBER_ME] ?: false }

    val tokenTimestamp: Flow<Long> = context.dataStore.data
        .map { preferences -> preferences[TOKEN_TIMESTAMP] ?: 0L }


    suspend fun getAccessToken(): String? {
        return accessToken.first()
    }

    suspend fun saveTokens(access: String, refresh: String, remember: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[ACCESS_TOKEN] = access
            preferences[REFRESH_TOKEN] = refresh
            preferences[REMEMBER_ME] = remember
            preferences[TOKEN_TIMESTAMP] = System.currentTimeMillis()
        }
    }

    suspend fun clearTokensIfNotRemembered() {
        val remember = rememberMe.first()
        if (!remember) {
            context.dataStore.edit { preferences ->
                preferences.remove(ACCESS_TOKEN)
                preferences.remove(REFRESH_TOKEN)
                preferences.remove(TOKEN_TIMESTAMP)
                preferences[REMEMBER_ME] = false
            }
        }
    }

    suspend fun clearAllTokens() {
        context.dataStore.edit { preferences ->
            preferences.remove(ACCESS_TOKEN)
            preferences.remove(REFRESH_TOKEN)
            preferences.remove(TOKEN_TIMESTAMP)
            preferences[REMEMBER_ME] = false
        }
    }
}
