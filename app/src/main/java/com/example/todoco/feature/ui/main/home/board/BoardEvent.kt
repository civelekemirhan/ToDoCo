package com.example.todoco.feature.ui.main.home.board

import com.example.todoco.feature.model.Todo

sealed class BoardEvent {
    data class Delete(val todo: Todo) : BoardEvent()
    data class Completed(val todo: Todo) : BoardEvent()
    data class Edit(val todo: Todo) : BoardEvent()
}