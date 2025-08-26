package com.example.todoco.common.di

import com.example.todoco.data.datastore.TokenDataStore
import com.example.todoco.data.datastore.TokenManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object TokenModule {

    @Provides
    @Singleton
    fun provideTokenManager(tokenDataStore: TokenDataStore): TokenManager {
        return TokenManager(tokenDataStore)
    }
}