package com.example.myrecipes.ui.presentation.features.recipes.detail.domain.repository

import com.example.myrecipes.core.domain.model.RecipeDetailModel
import com.example.myrecipes.core.domain.model.SimpleResponseModel
import com.example.myrecipes.core.util.ServiceResult

interface RecipeDetailRepository {
    suspend fun getRecipeById(recipeId: String): ServiceResult<RecipeDetailModel>
    suspend fun deleteRecipe(recipeId: String): ServiceResult<SimpleResponseModel>
}