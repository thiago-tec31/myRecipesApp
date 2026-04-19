package com.example.myrecipes.ui.presentation.features.recipes.search.domain.source

import com.example.myrecipes.core.domain.model.RecipesResponseModel
import com.example.myrecipes.core.util.ServiceResult

interface SearchRecipesRemoteDataSource {
    suspend fun search(nameOrIngredient: String): ServiceResult<List<RecipesResponseModel>>
}