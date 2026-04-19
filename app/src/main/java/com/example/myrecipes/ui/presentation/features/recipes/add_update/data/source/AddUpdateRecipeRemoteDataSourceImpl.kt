package com.example.myrecipes.ui.presentation.features.recipes.add_update.data.source

import com.example.myrecipes.core.data.remote.RecipesServiceApi
import com.example.myrecipes.core.domain.exceptions.ErrorResponseException
import com.example.myrecipes.core.domain.model.SimpleResponseModel
import com.example.myrecipes.core.util.ServiceResult
import com.example.myrecipes.ui.presentation.features.auth.register.data.mapper.toSimpleResponseModel
import com.example.myrecipes.ui.presentation.features.recipes.add_update.data.mappers.toAddUpdateRecipeRequest
import com.example.myrecipes.ui.presentation.features.recipes.add_update.domain.model.AddUpdateRecipeRequestModel
import com.example.myrecipes.ui.presentation.features.recipes.add_update.domain.source.AddUpdateRecipeRemoteDataSource
import io.ktor.client.plugins.ResponseException
import javax.inject.Inject

class AddUpdateRecipeRemoteDataSourceImpl @Inject constructor(
    private val serviceApi: RecipesServiceApi
): AddUpdateRecipeRemoteDataSource {

    override suspend fun addRecipe(addUpdateRecipeRequestModel: AddUpdateRecipeRequestModel): ServiceResult<SimpleResponseModel> {
        return try {
            val request = addUpdateRecipeRequestModel.toAddUpdateRecipeRequest()
            val response = serviceApi.addRecipe(request)
            if (response.isSuccessful) {
                ServiceResult.Success(response.toSimpleResponseModel())
            } else {
                ServiceResult.Error(message = response.message)
            }
        } catch (e: ResponseException) {
            ServiceResult.Error(e.response.status.value.toString(), e.response.status.description)
        } catch (e: ErrorResponseException) {
            ServiceResult.Error(code = e.error.httpCode.toString(), message = e.error.message)
        }
    }

    override suspend fun updateRecipe(
        recipeId: String,
        addUpdateRecipeRequestModel: AddUpdateRecipeRequestModel
    ): ServiceResult<SimpleResponseModel> {
        return try {
            val request = addUpdateRecipeRequestModel.toAddUpdateRecipeRequest()
            val response = serviceApi.updateRecipe(recipeId, request)
            if (response.isSuccessful) {
                ServiceResult.Success(response.toSimpleResponseModel())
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