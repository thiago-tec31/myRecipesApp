package com.example.myrecipes.ui.presentation.features.recipes.search.presentation

import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.myrecipes.ui.presentation.navigation.screens.HomeScreens

fun NavGraphBuilder.searchRecipesScreen(
    onNavigateUp: () -> Unit,
    onNavigateToRecipeDetailScreen: (String) -> Unit,
) {
    composable<HomeScreens.SearchScreen> {
        val viewModel: SearchRecipesViewModel = hiltViewModel()
        val uiState by viewModel.uiState.collectAsStateWithLifecycle()

        SearchRecipesScreen(
            uiState = uiState,
            onNavigateUp = onNavigateUp,
            onNavigateToRecipeDetailScreen = onNavigateToRecipeDetailScreen,
            onEvent = { viewModel.onEvent(it) }
        )
    }
}

fun NavController.navigateToSearchRecipesScreen() {
    navigate(HomeScreens.SearchScreen)
}