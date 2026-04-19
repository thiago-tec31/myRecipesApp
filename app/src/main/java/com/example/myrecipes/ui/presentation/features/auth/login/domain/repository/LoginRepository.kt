package com.example.myrecipes.ui.presentation.features.auth.login.domain.repository

import com.example.myrecipes.core.domain.model.UserData
import com.example.myrecipes.core.util.ServiceResult
import com.example.myrecipes.ui.presentation.features.auth.login.domain.model.AuthUserRequestModel
import com.example.myrecipes.ui.presentation.features.auth.login.domain.model.TokenResponseModel
import kotlinx.coroutines.flow.Flow

interface LoginRepository {
    suspend fun login(authUserRequest: AuthUserRequestModel): ServiceResult<TokenResponseModel>
    fun getData(): Flow<UserData>
    suspend fun saveData(token: String, userName: String)
    suspend fun clearAll()
}