package com.example.myrecipes.ui.presentation.features.recipes.list.data.mappers

import com.example.myrecipes.core.data.remote.responses.http.RecipesResponse
import com.example.myrecipes.core.domain.model.RecipesResponseModel

fun RecipesResponse.toRecipesResponseModel() : RecipesResponseModel {
    return RecipesResponseModel(id, name, category, ownerName, totalIngredients, preparationTime)
}