package com.example.myrecipes.ui.presentation.features.users.usersconnections.domain.source

import com.example.myrecipes.core.domain.model.SimpleResponseModel
import com.example.myrecipes.core.domain.model.UserResponseModel
import com.example.myrecipes.core.util.ServiceResult

interface UsersConnectionsRemoteDataSource {
    suspend fun getUsersConnections(): ServiceResult<List<UserResponseModel>>
    suspend fun removeConnection(userId: String): ServiceResult<SimpleResponseModel>
}