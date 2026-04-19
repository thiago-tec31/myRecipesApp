package com.example.myrecipes.ui.presentation.features.recipes.detail.domain.source

import com.example.myrecipes.core.domain.model.RecipeDetailModel
import com.example.myrecipes.core.domain.model.SimpleResponseModel
import com.example.myrecipes.core.util.ServiceResult

interface RecipeDetailRemoteDataSource {
    suspend fun getRecipeById(recipeId: String): ServiceResult<RecipeDetailModel>
    suspend fun deleteRecipe(recipeId: String): ServiceResult<SimpleResponseModel>
}