package com.example.myrecipes.ui.presentation.features.recipes.detail.presentation

import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.myrecipes.ui.presentation.navigation.screens.HomeScreens

fun NavGraphBuilder.recipeDetailScreen(
    onNavigateUp: () -> Unit,
    onNavigateToRecipesScreen: () -> Unit,
    onNavigateToAddUpdateRecipeScreen: (String?) -> Unit,
) {
    composable<HomeScreens.RecipeDetailScreen> {
        val viewModel: RecipeDetailViewModel = hiltViewModel()
        val uiState by viewModel.uiState.collectAsStateWithLifecycle()
        val sideEffectFlow = viewModel.sideEffectChannel

        RecipeDetailScreen(
            uiState = uiState,
            sideEffectFlow = sideEffectFlow,
            onNavigateUp = onNavigateUp,
            onNavigateToRecipesScreen = onNavigateToRecipesScreen,
            onNavigateToAddUpdateRecipeScreen = onNavigateToAddUpdateRecipeScreen,
            onEvent = { event -> viewModel.onEvent(event) }
        )
    }
}

fun NavController.navigateToRecipeDetailScreen(recipeId: String) {
    navigate(HomeScreens.RecipeDetailScreen(recipeId))
}