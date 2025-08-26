package com.example.todoco.data.datastore

import kotlinx.coroutines.flow.firstOrNull

class TokenManager(private val tokenDataStore: TokenDataStore) {
    var token: String? = null
        private set

    suspend fun loadToken() {
        token = tokenDataStore.accessToken.firstOrNull()
    }
}