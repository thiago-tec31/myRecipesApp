package com.example.myrecipes.ui.presentation.features.recipes.add_update.presentation

import com.example.myrecipes.core.domain.model.IngredientsModel

sealed class AddUpdateRecipeEvent {
    data class OnNameInputChange(val newValue: String) : AddUpdateRecipeEvent()
    data class OnCategoryInputChange(val newValue: String) : AddUpdateRecipeEvent()
    data class OnPreparationTimeInputChange(val newValue: String) : AddUpdateRecipeEvent()
    data class OnPreparationModeInputChange(val newValue: String) : AddUpdateRecipeEvent()
    data class OnIngredientProductNameInputChange(val newValue: String) : AddUpdateRecipeEvent()
    data class OnIngredientProductQuantityInputChange(val newValue: String) : AddUpdateRecipeEvent()
    data class OnRemoveIngredient(val ingredientsModel: IngredientsModel) : AddUpdateRecipeEvent()

    data object OnAddOrUpdateRecipe : AddUpdateRecipeEvent()
    data object OnAddIngredient : AddUpdateRecipeEvent()
}