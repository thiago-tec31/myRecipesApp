package com.example.myrecipes.ui.presentation.features.recipes.list.presentation

import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.myrecipes.ui.presentation.navigation.screens.HomeScreens

fun NavGraphBuilder.recipesScreen(
    onNavigateToAuthGraph: () -> Unit = {},
    onNavigateToProfileScreen: () -> Unit,
    onNavigateToSearchScreen: () -> Unit,
    onNavigateToAddRecipeScreen: () -> Unit,
    onNavigateToRecipeDetailScreen: (String) -> Unit,
    onNavigateToUsersConnectionsScreen: () -> Unit
) {
    composable<HomeScreens.RecipesScreen> {

        val viewModel: RecipesViewModel = hiltViewModel()
        val uiState by viewModel.uiState.collectAsStateWithLifecycle()
        val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()

        RecipesScreen(
            uiState = uiState,
            selectedCategory = selectedCategory,
            onLogout = {
                viewModel.logout()
                onNavigateToAuthGraph()
            },
            onSelectedCategory = {
                viewModel.selectedCategory(it)
            },
            onNavigateToSearchScreen =onNavigateToSearchScreen,
            onNavigateToProfileScreen = onNavigateToProfileScreen,
            onNavigateToUsersConnectionsScreen = onNavigateToUsersConnectionsScreen,
            onNavigateToRecipeDetailScreen = onNavigateToRecipeDetailScreen,
            onNavigateToAddRecipeScreen = onNavigateToAddRecipeScreen
        )
    }
}

fun NavController.clearStackAndNavigateToRecipeScreen() {
    navigate(HomeScreens.RecipesScreen){
        popUpTo(0)
    }
}

fun NavController.recreateAndNavigateToRecipesScreen() {
    navigate(HomeScreens.RecipesScreen){
        popUpTo(HomeScreens.RecipesScreen) {
            inclusive = true
        }
    }
}

