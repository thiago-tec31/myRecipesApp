package com.example.myrecipes.ui.presentation.features.recipes.search.domain.repository

import com.example.myrecipes.core.domain.model.RecipesResponseModel
import com.example.myrecipes.core.util.ServiceResult

interface SearchRecipesRepository {
    suspend fun search(nameOrIngredient: String): ServiceResult<List<RecipesResponseModel>>
}