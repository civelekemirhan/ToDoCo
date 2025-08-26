package com.example.todoco.feature.model

import kotlinx.serialization.Serializable

@Serializable
data class GroupRequest (
    val groupName: String
)