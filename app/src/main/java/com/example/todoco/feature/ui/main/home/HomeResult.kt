package com.example.todoco.feature.ui.main.home

import com.example.todoco.feature.model.Todo

sealed class HomeResult {
    data object Idle : HomeResult()
    data object Loading : HomeResult()
    data object Success : HomeResult()
    data class Error(val message: String) : HomeResult()

}