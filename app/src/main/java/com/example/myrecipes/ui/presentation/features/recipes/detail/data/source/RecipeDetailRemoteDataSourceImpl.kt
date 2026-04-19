package com.example.myrecipes.ui.presentation.features.recipes.detail.data.source

import com.example.myrecipes.core.data.remote.RecipesServiceApi
import com.example.myrecipes.core.domain.exceptions.ErrorResponseException
import com.example.myrecipes.core.domain.model.RecipeDetailModel
import com.example.myrecipes.core.domain.model.SimpleResponseModel
import com.example.myrecipes.core.util.ServiceResult
import com.example.myrecipes.ui.presentation.features.auth.register.data.mapper.toSimpleResponseModel
import com.example.myrecipes.ui.presentation.features.recipes.detail.data.mapper.toRecipeDetailModel
import com.example.myrecipes.ui.presentation.features.recipes.detail.domain.source.RecipeDetailRemoteDataSource
import io.ktor.client.plugins.ResponseException
import javax.inject.Inject

class RecipeDetailRemoteDataSourceImpl @Inject constructor(
    private val recipesServiceApi: RecipesServiceApi
): RecipeDetailRemoteDataSource {
    override suspend fun getRecipeById(recipeId: String): ServiceResult<RecipeDetailModel> {
        return try {
            val recipeDetailResponse = recipesServiceApi.getRecipeById(recipeId)
            ServiceResult.Success(recipeDetailResponse.toRecipeDetailModel())
        } catch (e: ResponseException) {
            ServiceResult.Error(e.response.status.value.toString(), e.response.status.description)
        } catch (e: ErrorResponseException) {
            ServiceResult.Error(code = e.error.httpCode.toString(), message = e.error.message)
        }
    }

    override suspend fun deleteRecipe(recipeId: String): ServiceResult<SimpleResponseModel> {
        return try {
            val simplesResponse = recipesServiceApi.deleteRecipe(recipeId)
            if (simplesResponse.isSuccessful) {
                ServiceResult.Success(simplesResponse.toSimpleResponseModel())
            } else {
                ServiceResult.Error(message = simplesResponse.message)
            }
        } catch (e: ResponseException) {
            ServiceResult.Error(e.response.status.value.toString(), e.response.status.description)
        } catch (e: ErrorResponseException) {
            ServiceResult.Error(code = e.error.httpCode.toString(), message = e.error.message)
        }
    }
}