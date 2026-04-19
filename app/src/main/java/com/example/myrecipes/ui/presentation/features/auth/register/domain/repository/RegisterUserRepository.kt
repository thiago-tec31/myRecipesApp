package com.example.myrecipes.ui.presentation.features.auth.register.domain.repository

import com.example.myrecipes.core.domain.model.SimpleResponseModel
import com.example.myrecipes.core.util.ServiceResult
import com.example.myrecipes.ui.presentation.features.auth.register.domain.model.AddUserRequestModel

interface RegisterUserRepository {
    suspend fun registerUser(addUserRequestModel: AddUserRequestModel): ServiceResult<SimpleResponseModel>
}