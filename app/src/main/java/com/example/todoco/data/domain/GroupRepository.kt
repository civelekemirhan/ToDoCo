package com.example.todoco.data.domain

import com.example.todoco.feature.model.BaseResponse
import com.example.todoco.feature.model.Group
import com.example.todoco.feature.model.GroupRequest
import retrofit2.Response

interface GroupRepository {

    suspend fun getAllGroups(): Response<BaseResponse<List<Group>>>

    suspend fun addGroup(groupRequest: GroupRequest): Response<BaseResponse<Group>>

    suspend fun deleteGroup(groupId: Long): Response<Boolean>

    suspend fun updateGroup(groupId: Long, groupRequest: GroupRequest): Response<BaseResponse<Group>>


}