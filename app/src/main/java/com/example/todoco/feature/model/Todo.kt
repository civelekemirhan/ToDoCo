package com.example.todoco.feature.model

import kotlinx.serialization.Serializable

@Serializable
data class Todo(
    val id:Long,
    val title:String,
    val content:String,
    val createTime:String,
    val priorityType:PriorityType,
    val groupName:String,
    val completed:Boolean
)