package com.example.myrecipes.ui.presentation.features.users.usersconnections.data.repository

import com.example.myrecipes.core.domain.model.SimpleResponseModel
import com.example.myrecipes.core.domain.model.UserResponseModel
import com.example.myrecipes.core.util.DispatcherProvider
import com.example.myrecipes.core.util.ServiceResult
import com.example.myrecipes.ui.presentation.features.users.usersconnections.domain.repository.UsersConnectionsRepository
import com.example.myrecipes.ui.presentation.features.users.usersconnections.domain.source.UsersConnectionsRemoteDataSource
import kotlinx.coroutines.withContext
import javax.inject.Inject

class UsersConnectionsRepositoryImpl @Inject constructor(
    private val remoteDataSource: UsersConnectionsRemoteDataSource,
    private val dispatcherProvider: DispatcherProvider
): UsersConnectionsRepository {
    override suspend fun getUsersConnections(): ServiceResult<List<UserResponseModel>> {
        return withContext(dispatcherProvider.io()) {
            remoteDataSource.getUsersConnections()
        }
    }

    override suspend fun removeConnection(userId: String): ServiceResult<SimpleResponseModel> {
        return withContext(dispatcherProvider.io()) {
            remoteDataSource.removeConnection(userId)
        }
    }
}