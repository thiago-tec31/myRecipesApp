package com.example.myrecipes.ui.presentation.features.recipes.search.presentation.state

import androidx.compose.foundation.text.input.TextFieldState
import com.example.myrecipes.core.domain.model.RecipesResponseModel

data class SearchRecipesState(
    val queryTextState: TextFieldState = TextFieldState(),
    val isEmpty: Boolean = false,
    val searchIsEmpty: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val recipes: List<RecipesResponseModel> = emptyList()
)
