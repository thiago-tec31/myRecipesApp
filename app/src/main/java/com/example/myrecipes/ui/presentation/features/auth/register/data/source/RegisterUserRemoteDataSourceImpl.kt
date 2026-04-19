package com.example.myrecipes.ui.presentation.features.auth.register.data.source

import com.example.myrecipes.core.data.remote.RecipesServiceApi
import com.example.myrecipes.core.domain.model.SimpleResponseModel
import com.example.myrecipes.core.util.ServiceResult
import com.example.myrecipes.ui.presentation.features.auth.register.data.mapper.toAddUserRequest
import com.example.myrecipes.ui.presentation.features.auth.register.data.mapper.toSimpleResponseModel
import com.example.myrecipes.ui.presentation.features.auth.register.domain.model.AddUserRequestModel
import com.example.myrecipes.ui.presentation.features.auth.register.domain.source.RegisterUserRemoteDataSource
import io.ktor.client.plugins.ResponseException
import javax.inject.Inject

class RegisterUserRemoteDataSourceImpl @Inject constructor(
    private val recipesServiceApi: RecipesServiceApi
): RegisterUserRemoteDataSource {
    override suspend fun registerUser(addUserRequestModel: AddUserRequestModel): ServiceResult<SimpleResponseModel> {
        return try {
            val addUserRequest = addUserRequestModel.toAddUserRequest()
            val response = recipesServiceApi.register(addUserRequest)
            if (response.isSuccessful) {
                ServiceResult.Success(response.toSimpleResponseModel())
            } else {
                ServiceResult.Error(message = response.message)
            }
        } catch (e: ResponseException) {
            ServiceResult.Error(e.response.status.value.toString(), e.response.status.description)
        } catch (e: Exception) {
            ServiceResult.Error(message = e.message.toString())
        }
    }
}