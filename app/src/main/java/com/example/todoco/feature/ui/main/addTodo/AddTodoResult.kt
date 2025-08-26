package com.example.todoco.feature.ui.main.addTodo

import com.example.todoco.feature.model.Todo

sealed class AddTodoResult {
    object Idle : AddTodoResult()
    object Loading : AddTodoResult()
    data class Success(val todoResponse: Todo) : AddTodoResult()
    data class Error(val message: String) : AddTodoResult()

}