package com.example.todoco.feature.ui.main.home.group

import com.example.todoco.data.api.ApiService
import com.example.todoco.data.domain.GroupRepository
import com.example.todoco.feature.model.BaseResponse
import com.example.todoco.feature.model.Group
import com.example.todoco.feature.model.GroupRequest
import retrofit2.Response
import javax.inject.Inject

class GroupRepositoryImpl @Inject constructor(private val apiService: ApiService): GroupRepository {
    override suspend fun getAllGroups(): Response<BaseResponse<List<Group>>> {
       return apiService.getAllGroups()
    }

    override suspend fun addGroup(groupRequest: GroupRequest): Response<BaseResponse<Group>> {
        return apiService.addGroup(groupRequest)
    }

    override suspend fun deleteGroup(groupId: Long): Response<Boolean> {
        return apiService.deleteGroup(groupId)
    }

    override suspend fun updateGroup(
        groupId: Long,
        groupRequest: GroupRequest
    ): Response<BaseResponse<Group>> {
        return apiService.updateGroup(groupId, groupRequest)
    }
}