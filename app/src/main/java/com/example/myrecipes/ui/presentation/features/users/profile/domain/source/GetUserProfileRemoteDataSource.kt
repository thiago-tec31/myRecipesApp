package com.example.myrecipes.ui.presentation.features.users.profile.domain.source

import com.example.myrecipes.core.domain.model.UserResponseModel
import com.example.myrecipes.core.util.ServiceResult

interface GetUserProfileRemoteDataSource {
    suspend fun getUserProfile(): ServiceResult<UserResponseModel>
}