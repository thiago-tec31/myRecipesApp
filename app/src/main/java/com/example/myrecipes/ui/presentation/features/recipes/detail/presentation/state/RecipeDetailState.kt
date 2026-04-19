package com.example.myrecipes.ui.presentation.features.recipes.detail.presentation.state

import com.example.myrecipes.core.domain.model.RecipeDetailModel

data class RecipeDetailState(
    val isLoading: Boolean = false,
    val dialogState: Boolean = false,
    val errorMessage: String? = null,
    val successfullyDeletedRecipe: Boolean = false,
    val recipeDetailModel: RecipeDetailModel? = null
)