package com.example.myrecipes.ui.presentation.features.users.usersconnections.data.source

import com.example.myrecipes.core.data.remote.RecipesServiceApi
import com.example.myrecipes.core.domain.exceptions.ErrorResponseException
import com.example.myrecipes.core.domain.model.SimpleResponseModel
import com.example.myrecipes.core.domain.model.UserResponseModel
import com.example.myrecipes.core.util.ServiceResult
import com.example.myrecipes.ui.presentation.features.users.mappers.toUserResponseModelList
import com.example.myrecipes.ui.presentation.features.users.usersconnections.domain.source.UsersConnectionsRemoteDataSource
import io.ktor.client.plugins.ResponseException
import javax.inject.Inject

class UsersConnectionsRemoteDataSourceImpl @Inject constructor(
    private val serviceApi: RecipesServiceApi
): UsersConnectionsRemoteDataSource {
    override suspend fun getUsersConnections(): ServiceResult<List<UserResponseModel>> {
        return try {
            val response = serviceApi.getUsersConnections()
            ServiceResult.Success(response.toUserResponseModelList())
        } catch (e: ResponseException) {
            ServiceResult.Error(e.response.status.value.toString(), e.response.status.description)
        } catch (e: ErrorResponseException) {
            ServiceResult.Error(code = e.error.httpCode.toString(), message = e.error.message)
        }
    }

    override suspend fun removeConnection(userId: String): ServiceResult<SimpleResponseModel> {
        TODO("Not yet implemented")
    }
}