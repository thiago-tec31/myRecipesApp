package com.example.myrecipes.ui.presentation.features.recipes.detail.data.mapper

import com.example.myrecipes.core.data.remote.responses.http.IngredientsResponse
import com.example.myrecipes.core.data.remote.responses.http.RecipesDetailsResponse
import com.example.myrecipes.core.domain.model.IngredientsModel
import com.example.myrecipes.core.domain.model.RecipeDetailModel

fun IngredientsResponse.toIngredientsModel(): IngredientsModel {
    return IngredientsModel(id, name, quantity)
}

fun RecipesDetailsResponse.toRecipeDetailModel(): RecipeDetailModel {
    return RecipeDetailModel(
        id = id,
        name = name,
        category = category,
        preparationTime = preparationTime,
        preparationMode = preparationMode,
        createAt = createAt,
        ingredients = ingredients.map { it.toIngredientsModel() },
    )
}