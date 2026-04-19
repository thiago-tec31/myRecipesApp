package com.example.myrecipes.ui.presentation.features.users.profile.data.repository

import com.example.myrecipes.core.domain.model.UserResponseModel
import com.example.myrecipes.core.util.DispatcherProvider
import com.example.myrecipes.core.util.ServiceResult
import com.example.myrecipes.ui.presentation.features.users.profile.domain.repository.GetUserProfileRepository
import com.example.myrecipes.ui.presentation.features.users.profile.domain.source.GetUserProfileRemoteDataSource
import kotlinx.coroutines.withContext
import javax.inject.Inject

class GetUserProfileRepositoryImpl @Inject constructor(
    private val remoteDataSource: GetUserProfileRemoteDataSource,
    private val dispatcherProvider: DispatcherProvider
): GetUserProfileRepository {
    override suspend fun getUserProfile(): ServiceResult<UserResponseModel> {
        return withContext(dispatcherProvider.io()) {
            remoteDataSource.getUserProfile()
        }
    }
}