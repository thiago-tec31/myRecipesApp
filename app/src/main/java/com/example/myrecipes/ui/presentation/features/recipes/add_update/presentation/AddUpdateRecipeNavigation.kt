package com.example.myrecipes.ui.presentation.features.recipes.add_update.presentation

import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.myrecipes.ui.presentation.navigation.screens.HomeScreens
import androidx.compose.runtime.getValue
import androidx.navigation.NavController

fun NavGraphBuilder.addUpdateRecipeScreen(
    onNavigateUp: () -> Unit,
    onNavigateToRecipeScreen: () -> Unit
) {
    composable<HomeScreens.AddRecipeScreen> {

        val viewModel: AddUpdateRecipeViewModel = hiltViewModel()
        val uiState by viewModel.uiState.collectAsStateWithLifecycle()

        val sideEffectFlow = viewModel.sideEffectChannel

        val addIngredientDialogShown = viewModel.isAddIngredientDialogShown
        val ingredients = viewModel.ingredients
        val buttonEnabled = uiState.isInputValid && ingredients.isNotEmpty()

        AddUpdateRecipeScreen(
            uiState = uiState,
            sideEffectFlow = sideEffectFlow,
            ingredients = ingredients,
            buttonEnabled = buttonEnabled,
            addIngredientDialogShown = addIngredientDialogShown,
            onDismiss = { viewModel.onDismissDialog() },
            onOpenDialog = { viewModel.onOpenDialog() },
            onEvent = { viewModel.onEvent(it) },
            onNavigateUp = onNavigateUp,
            onNavigateToRecipeScreen = onNavigateToRecipeScreen
        )
    }
}

fun NavController.navigateToAddUpdateRecipeScreen(recipeId: String? = null) {
    navigate(HomeScreens.AddRecipeScreen(recipeId))

}