package com.example.myrecipes.ui.presentation.features.auth.register.data.repository

import com.example.myrecipes.core.domain.model.SimpleResponseModel
import com.example.myrecipes.core.util.DispatcherProvider
import com.example.myrecipes.core.util.ServiceResult
import com.example.myrecipes.ui.presentation.features.auth.register.domain.model.AddUserRequestModel
import com.example.myrecipes.ui.presentation.features.auth.register.domain.repository.RegisterUserRepository
import com.example.myrecipes.ui.presentation.features.auth.register.domain.source.RegisterUserRemoteDataSource
import kotlinx.coroutines.withContext
import javax.inject.Inject

class RegisterUserRepositoryImpl @Inject constructor(
    private val remoteDataSource: RegisterUserRemoteDataSource,
    private val dispatcherProvider: DispatcherProvider
) : RegisterUserRepository {
    override suspend fun registerUser(addUserRequestModel: AddUserRequestModel): ServiceResult<SimpleResponseModel> {
        return withContext(dispatcherProvider.io()) {
            remoteDataSource.registerUser(addUserRequestModel)
        }
    }
}
