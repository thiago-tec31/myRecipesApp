package com.example.myrecipes.ui.presentation.features.recipes.list.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Logout
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.myrecipes.ui.presentation.components.bottombar.BottomBar
import com.example.myrecipes.ui.presentation.components.topbar.CommonTopBar
import com.example.myrecipes.ui.presentation.features.recipes.list.presentation.components.RecipesContent
import com.example.myrecipes.ui.presentation.features.recipes.list.presentation.state.RecipesUiState

@Composable
fun RecipesScreen(
    uiState: RecipesUiState,
    selectedCategory: Int?,
    onLogout: () -> Unit,
    onSelectedCategory: (Int?) -> Unit,
    onNavigateToProfileScreen: () -> Unit,
    onNavigateToSearchScreen: () -> Unit,
    onNavigateToAddRecipeScreen: () -> Unit,
    onNavigateToRecipeDetailScreen: (String) -> Unit,
    onNavigateToUsersConnectionsScreen: () -> Unit
) {
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            CommonTopBar(
                title = "Olá, ${uiState.userName}",
                actionImageVector = Icons.AutoMirrored.Outlined.Logout,
                onActionIconButton = { onLogout() }
            )
        },
        bottomBar = {
            BottomBar(
                onNavigationToAddRecipeScreen = onNavigateToAddRecipeScreen,
                onNavigationToSearchScreen = onNavigateToSearchScreen,
                onNavigationToProfileScreen = onNavigateToProfileScreen,
                onNavigationToUsersConnectionsScreen = onNavigateToUsersConnectionsScreen
            )
        },
        content = { paddingValues ->
            Box(modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
            ) {
                RecipesContent(
                    selectedCategory = selectedCategory,
                    onSelectedCategory = { onSelectedCategory ->
                        onSelectedCategory(onSelectedCategory)
                    },
                    isEmpty = uiState.isEmpty,
                    isLoading = uiState.isLoading,
                    errorMessage = uiState.errorMessage,
                    recipes = uiState.recipes,
                    onNavigateToRecipeDetailScreen = onNavigateToRecipeDetailScreen
                )
            }
        }
    )
}