package com.example.todoco.feature.ui.main.home.group

import com.example.todoco.feature.model.Group

sealed class GroupEvent {
    data class Delete(val groupId: Long) : GroupEvent()
    data class Edit(val groupId: Long,val groupName: String) : GroupEvent()
    data class Add(val groupName: String) : GroupEvent()
    data class SelectGroup(val group: Group) : GroupEvent()
}