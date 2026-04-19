package com.example.myrecipes.ui.presentation.features.recipes.list.domain.repository

import com.example.myrecipes.core.domain.model.RecipesResponseModel
import com.example.myrecipes.core.util.ServiceResult

interface GetRecipesByUserRepository {
    suspend fun getRecipesByUser(category: Int? = null): ServiceResult<List<RecipesResponseModel>>
}