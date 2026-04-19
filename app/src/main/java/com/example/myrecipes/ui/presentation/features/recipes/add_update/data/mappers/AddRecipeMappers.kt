package com.example.myrecipes.ui.presentation.features.recipes.add_update.data.mappers

import com.example.myrecipes.core.data.remote.requests.http.AddIngredientsRequest
import com.example.myrecipes.core.data.remote.requests.http.AddUpdateRecipeRequest
import com.example.myrecipes.core.domain.model.IngredientsModel
import com.example.myrecipes.ui.presentation.features.recipes.add_update.domain.model.AddUpdateRecipeRequestModel

fun IngredientsModel.toAddIngredientsRequestModel(): AddIngredientsRequest {
    return AddIngredientsRequest(name = name, quantity = quantity)
}

fun AddUpdateRecipeRequestModel.toAddUpdateRecipeRequest(): AddUpdateRecipeRequest {
    return AddUpdateRecipeRequest(
        name = name,
        category = category,
        preparationTime = preparationTime,
        preparationMode = preparationMode,
        ingredients = ingredients.map { it.toAddIngredientsRequestModel() }
    )
}