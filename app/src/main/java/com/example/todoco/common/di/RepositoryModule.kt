package com.example.todoco.common.di

import com.example.todoco.data.api.ApiService
import com.example.todoco.data.domain.GroupRepository
import com.example.todoco.data.domain.LoginRepository
import com.example.todoco.data.domain.RegisterRepository
import com.example.todoco.data.domain.TodoRepository
import com.example.todoco.data.domain.UserRepository
import com.example.todoco.feature.ui.auth.login.LoginRepositoryImpl
import com.example.todoco.feature.ui.auth.register.RegisterRepositoryImpl
import com.example.todoco.feature.ui.main.TodoRepositoryImpl
import com.example.todoco.feature.ui.main.home.group.GroupRepositoryImpl
import com.example.todoco.feature.ui.main.profile.UserRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {


    @Provides
    @Singleton
    fun providesRegisterRepository(apiService: ApiService): RegisterRepository {
        return RegisterRepositoryImpl(apiService);
    }

    @Provides
    @Singleton
    fun providesLoginRepository(apiService: ApiService): LoginRepository {
        return LoginRepositoryImpl(apiService);
    }

    @Provides
    @Singleton
    fun providesTodoRepository(apiService: ApiService): TodoRepository {
        return TodoRepositoryImpl(apiService);
    }

    @Provides
    @Singleton
    fun providesGroupRepository(apiService: ApiService): GroupRepository {
        return GroupRepositoryImpl(apiService);
    }

    @Provides
    @Singleton
    fun providesUserRepository(apiService: ApiService): UserRepository {
        return UserRepositoryImpl(apiService);
    }



}