package com.example.myrecipes.ui.presentation.features.recipes.detail.data.repository

import com.example.myrecipes.core.domain.model.RecipeDetailModel
import com.example.myrecipes.core.domain.model.SimpleResponseModel
import com.example.myrecipes.core.util.DispatcherProvider
import com.example.myrecipes.core.util.ServiceResult
import com.example.myrecipes.ui.presentation.features.recipes.detail.domain.repository.RecipeDetailRepository
import com.example.myrecipes.ui.presentation.features.recipes.detail.domain.source.RecipeDetailRemoteDataSource
import kotlinx.coroutines.withContext
import javax.inject.Inject

class RecipeDetailRepositoryImpl @Inject constructor(
    private val recipeDetailRemoteDataSource: RecipeDetailRemoteDataSource,
    private val dispatcherProvider: DispatcherProvider
): RecipeDetailRepository  {
    override suspend fun getRecipeById(recipeId: String): ServiceResult<RecipeDetailModel> {
        return withContext(dispatcherProvider.io()) {
            recipeDetailRemoteDataSource.getRecipeById(recipeId)
        }
    }

    override suspend fun deleteRecipe(recipeId: String): ServiceResult<SimpleResponseModel> {
        return withContext(dispatcherProvider.io()) {
            recipeDetailRemoteDataSource.deleteRecipe(recipeId)
        }
    }
}