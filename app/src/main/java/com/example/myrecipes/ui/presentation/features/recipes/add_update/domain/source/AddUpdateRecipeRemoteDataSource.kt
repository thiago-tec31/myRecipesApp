package com.example.myrecipes.ui.presentation.features.recipes.add_update.domain.source

import com.example.myrecipes.core.domain.model.SimpleResponseModel
import com.example.myrecipes.core.util.ServiceResult
import com.example.myrecipes.ui.presentation.features.recipes.add_update.domain.model.AddUpdateRecipeRequestModel

interface AddUpdateRecipeRemoteDataSource {
    suspend fun addRecipe(addUpdateRecipeRequest: AddUpdateRecipeRequestModel): ServiceResult<SimpleResponseModel>
    suspend fun updateRecipe(recipeId: String, addUpdateRecipeRequest: AddUpdateRecipeRequestModel): ServiceResult<SimpleResponseModel>
}