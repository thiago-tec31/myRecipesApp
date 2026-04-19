package com.example.myrecipes.ui.presentation.features.users.profile.data.source

import com.example.myrecipes.core.data.remote.RecipesServiceApi
import com.example.myrecipes.core.domain.exceptions.ErrorResponseException
import com.example.myrecipes.core.domain.model.UserResponseModel
import com.example.myrecipes.core.util.ServiceResult
import com.example.myrecipes.ui.presentation.features.users.mappers.toUserResponseModel
import com.example.myrecipes.ui.presentation.features.users.profile.domain.source.GetUserProfileRemoteDataSource
import io.ktor.client.plugins.ResponseException
import javax.inject.Inject

class GetUserProfileRemoteDataSourceImpl @Inject constructor(
    private val serviceApi: RecipesServiceApi
): GetUserProfileRemoteDataSource  {
    override suspend fun getUserProfile(): ServiceResult<UserResponseModel> {
        return try {
            val response = serviceApi.getProfileUser()
            ServiceResult.Success(response.toUserResponseModel())
        } catch (e: ResponseException) {
            ServiceResult.Error(e.response.status.value.toString(), e.response.status.description)
        } catch (e: ErrorResponseException) {
            ServiceResult.Error(code = e.error.httpCode.toString(), message = e.error.message)
        }
    }
}