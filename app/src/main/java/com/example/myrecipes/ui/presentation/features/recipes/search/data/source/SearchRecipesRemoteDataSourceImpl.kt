package com.example.myrecipes.ui.presentation.features.recipes.search.data.source

import com.example.myrecipes.core.data.remote.RecipesServiceApi
import com.example.myrecipes.core.domain.exceptions.ErrorResponseException
import com.example.myrecipes.core.domain.model.RecipesResponseModel
import com.example.myrecipes.core.util.ServiceResult
import com.example.myrecipes.ui.presentation.features.recipes.list.data.mappers.toRecipesResponseModel
import com.example.myrecipes.ui.presentation.features.recipes.search.domain.source.SearchRecipesRemoteDataSource
import io.ktor.client.plugins.ResponseException
import javax.inject.Inject

class SearchRecipesRemoteDataSourceImpl @Inject constructor(
    private val recipesServiceApi: RecipesServiceApi
): SearchRecipesRemoteDataSource {
    override suspend fun search(nameOrIngredient: String): ServiceResult<List<RecipesResponseModel>> {
        return try {
            val recipesResponse = recipesServiceApi.searchRecipes(nameOrIngredient)
            val recipesResponseModel = recipesResponse.map { it.toRecipesResponseModel() }
            ServiceResult.Success(recipesResponseModel)
        } catch (e: ResponseException) {
            ServiceResult.Error(code = e.response.status.value.toString(), message = e.response.status.description)
        } catch (e: ErrorResponseException) {
            ServiceResult.Error(code = e.error.httpCode.toString(), message = e.error.message)
        }
    }
}