package com.example.todoco.feature.model

import kotlinx.serialization.Serializable

@Serializable
data class TodoRequest(
    val title:String,
    val content:String,
    val priorityType:PriorityType,
    val groupId:Long,
)