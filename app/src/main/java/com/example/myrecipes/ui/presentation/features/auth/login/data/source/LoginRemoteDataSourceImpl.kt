package com.example.myrecipes.ui.presentation.features.auth.login.data.source

import com.example.myrecipes.core.data.remote.RecipesServiceApi
import com.example.myrecipes.core.domain.exceptions.ErrorResponseException
import com.example.myrecipes.core.util.ServiceResult
import com.example.myrecipes.ui.presentation.features.auth.login.data.mapper.toAuthUserRequest
import com.example.myrecipes.ui.presentation.features.auth.login.data.mapper.toTokenResponseModel
import com.example.myrecipes.ui.presentation.features.auth.login.domain.model.AuthUserRequestModel
import com.example.myrecipes.ui.presentation.features.auth.login.domain.model.TokenResponseModel
import com.example.myrecipes.ui.presentation.features.auth.login.domain.source.LoginRemoteDataSource
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.RedirectResponseException
import io.ktor.client.plugins.ResponseException
import io.ktor.client.plugins.ServerResponseException
import javax.inject.Inject

class LoginRemoteDataSourceImpl @Inject constructor(
    private val recipesServiceApi: RecipesServiceApi
): LoginRemoteDataSource {
    override suspend fun login(authUserRequestModel: AuthUserRequestModel): ServiceResult<TokenResponseModel> {
        return try {
            val response = recipesServiceApi.login(authUserRequestModel.toAuthUserRequest())
            if (response.isSuccessful) {
                ServiceResult.Success(response.toTokenResponseModel())
            } else {
                ServiceResult.Error(message = response.message)
            }
        } catch (e: ResponseException) {
            ServiceResult.Error(e.response.status.value.toString(), e.response.status.description)
        } catch (e: ErrorResponseException) {
            ServiceResult.Error(code = e.error.httpCode.toString(), message = e.error.message)
        }
    }
}