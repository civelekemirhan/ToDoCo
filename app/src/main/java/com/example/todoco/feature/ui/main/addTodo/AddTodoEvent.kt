package com.example.todoco.feature.ui.main.addTodo

import com.example.todoco.feature.model.PriorityType

sealed class AddTodoEvent {
    data class TitleChanged(val title: String) : AddTodoEvent()
    data class ContentChanged(val content: String) : AddTodoEvent()
    data class PriorityTypeChanged(val priorityType: PriorityType) : AddTodoEvent()
    data class GroupIdChanged(val groupId: Long) : AddTodoEvent()
    data object AddTodo : AddTodoEvent()

}