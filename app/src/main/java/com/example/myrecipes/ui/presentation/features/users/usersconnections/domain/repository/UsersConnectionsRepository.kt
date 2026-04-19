package com.example.myrecipes.ui.presentation.features.users.usersconnections.domain.repository

import com.example.myrecipes.core.domain.model.SimpleResponseModel
import com.example.myrecipes.core.domain.model.UserResponseModel
import com.example.myrecipes.core.util.ServiceResult

interface UsersConnectionsRepository {
    suspend fun getUsersConnections(): ServiceResult<List<UserResponseModel>>
    suspend fun removeConnection(userId: String): ServiceResult<SimpleResponseModel>
}