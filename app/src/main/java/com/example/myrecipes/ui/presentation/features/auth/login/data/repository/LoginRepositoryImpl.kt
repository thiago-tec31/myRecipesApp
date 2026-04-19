package com.example.myrecipes.ui.presentation.features.auth.login.data.repository

import com.example.myrecipes.core.data.local.datastore.DataStoreLocalDataSource
import com.example.myrecipes.core.domain.model.UserData
import com.example.myrecipes.core.util.DispatcherProvider
import com.example.myrecipes.core.util.ServiceResult
import com.example.myrecipes.ui.presentation.features.auth.login.domain.model.AuthUserRequestModel
import com.example.myrecipes.ui.presentation.features.auth.login.domain.model.TokenResponseModel
import com.example.myrecipes.ui.presentation.features.auth.login.domain.repository.LoginRepository
import com.example.myrecipes.ui.presentation.features.auth.login.domain.source.LoginRemoteDataSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject

class LoginRepositoryImpl @Inject constructor(
    private val remoteDataSource: LoginRemoteDataSource,
    private val localDataSource: DataStoreLocalDataSource,
    private val dispatcherProvider: DispatcherProvider
): LoginRepository {

    override suspend fun login(authUserRequest: AuthUserRequestModel): ServiceResult<TokenResponseModel> {
        return withContext(dispatcherProvider.io()) {
            remoteDataSource.login(authUserRequest)
        }
    }

    override fun getData(): Flow<UserData> = localDataSource.getData()

    override suspend fun saveData(token: String, userName: String) {
        return withContext(dispatcherProvider.io()) {
            localDataSource.saveData(token, userName)
        }
    }

    override suspend fun clearAll() {
        return withContext(dispatcherProvider.io()) {
            localDataSource.clearAll()
        }
    }
}