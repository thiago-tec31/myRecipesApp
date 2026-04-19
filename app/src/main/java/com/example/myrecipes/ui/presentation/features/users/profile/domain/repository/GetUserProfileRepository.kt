package com.example.myrecipes.ui.presentation.features.users.profile.domain.repository

import com.example.myrecipes.core.domain.model.UserResponseModel
import com.example.myrecipes.core.util.ServiceResult

interface GetUserProfileRepository {
    suspend fun getUserProfile(): ServiceResult<UserResponseModel>
}