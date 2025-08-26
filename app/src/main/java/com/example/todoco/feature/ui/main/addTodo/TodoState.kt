package com.example.todoco.feature.ui.main.addTodo

import com.example.todoco.feature.model.PriorityType

data class TodoState(
    val title : String = "",
    val content : String = "",
    val groupId : Long = 1,
    val priorityType : PriorityType = PriorityType.LOW,
)