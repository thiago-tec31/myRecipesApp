package com.example.myrecipes.ui.presentation.features.recipes.list.data.source

import com.example.myrecipes.core.data.remote.RecipesServiceApi
import com.example.myrecipes.core.domain.exceptions.ErrorResponseException
import com.example.myrecipes.core.domain.model.RecipesResponseModel
import com.example.myrecipes.core.util.ServiceResult
import com.example.myrecipes.ui.presentation.features.recipes.list.data.mappers.toRecipesResponseModel
import com.example.myrecipes.ui.presentation.features.recipes.list.domain.source.GetRecipesByUserRemoteDataSource
import io.ktor.client.plugins.ResponseException
import javax.inject.Inject

class GetRecipesByUserRemoteDataSourceImpl @Inject constructor(
    private val recipesServiceApi: RecipesServiceApi
): GetRecipesByUserRemoteDataSource  {
    override suspend fun getRecipesByUser(category: Int?): ServiceResult<List<RecipesResponseModel>> {
        return try {
            val recipesResponse = recipesServiceApi.getRecipesByUser(category)
            val recipesResponseModel = recipesResponse.map {
                it.toRecipesResponseModel()
            }
            ServiceResult.Success(recipesResponseModel)
        } catch (e: ResponseException) {
            ServiceResult.Error(e.response.status.value.toString(), e.response.status.description)
        } catch (e: ErrorResponseException) {
            ServiceResult.Error(code = e.error.httpCode.toString(), message = e.error.message)
        }
    }
}