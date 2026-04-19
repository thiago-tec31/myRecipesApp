package com.example.myrecipes.ui.presentation.navigation.graphs

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.navigation
import com.example.myrecipes.ui.presentation.features.recipes.add_update.presentation.addUpdateRecipeScreen
import com.example.myrecipes.ui.presentation.features.users.profile.presentation.profileUserScreen
import com.example.myrecipes.ui.presentation.features.recipes.detail.presentation.recipeDetailScreen
import com.example.myrecipes.ui.presentation.features.recipes.list.presentation.recipesScreen
import com.example.myrecipes.ui.presentation.navigation.screens.Graphs
import com.example.myrecipes.ui.presentation.navigation.screens.HomeScreens
import com.example.myrecipes.ui.presentation.features.recipes.search.presentation.searchRecipesScreen
import com.example.myrecipes.ui.presentation.features.shared.presentation.navigation.createQrcodeScreen
import com.example.myrecipes.ui.presentation.features.shared.presentation.navigation.readQrcodeScreen
import com.example.myrecipes.ui.presentation.features.shared.presentation.navigation.websocketsUpdatesScreen
import com.example.myrecipes.ui.presentation.features.users.usersconnections.presentation.usersConnectionsScreen

fun NavGraphBuilder.homeGraph(
    onNavigateUp: () -> Unit,
    onNavigateToAuthGraph: () -> Unit = {},
    onNavigateToProfileScreen: () -> Unit,
    onNavigateToSearchScreen: () -> Unit,
    onNavigateToAddRecipeScreen: (String?) -> Unit,
    onNavigateToRecipeDetailScreen: (String) -> Unit,
    onNavigateToUsersConnectionsScreen: () -> Unit,
    onNavigateToRecipeScreen: () -> Unit,
    onRecreateAndNavigateToRecipeScreen: () -> Unit,
    onNavigateToReadQrCodeScreen: () -> Unit,
    onNavigateToCreateQrCodeScreen: () -> Unit,
    onNavigateToWebsocketUpdatesScreen: (qrcode: String) -> Unit
) {
    navigation<Graphs.HomeGraph>(startDestination = HomeScreens.RecipesScreen) {
        recipesScreen(
            onNavigateToAuthGraph = onNavigateToAuthGraph,
            onNavigateToProfileScreen = onNavigateToProfileScreen,
            onNavigateToSearchScreen = onNavigateToSearchScreen,
            onNavigateToAddRecipeScreen = { onNavigateToAddRecipeScreen("") },
            onNavigateToRecipeDetailScreen = onNavigateToRecipeDetailScreen,
            onNavigateToUsersConnectionsScreen = onNavigateToUsersConnectionsScreen
        )
        addUpdateRecipeScreen(
            onNavigateUp = onNavigateUp,
            onNavigateToRecipeScreen = onNavigateToRecipeScreen
        )
        recipeDetailScreen(
            onNavigateUp = onNavigateUp,
            onNavigateToRecipesScreen = onRecreateAndNavigateToRecipeScreen,
            onNavigateToAddUpdateRecipeScreen = { recipeId ->
                onNavigateToAddRecipeScreen(recipeId)
            }
        )
        searchRecipesScreen(
            onNavigateUp = onNavigateUp,
            onNavigateToRecipeDetailScreen = onNavigateToRecipeDetailScreen
        )
        profileUserScreen(onNavigateUp = onNavigateUp)
        usersConnectionsScreen(
            onNavigateUp = onNavigateUp,
            onNavigateToReadQrCodeScreen = onNavigateToReadQrCodeScreen,
            onNavigateToCreateQrCodeScreen = onNavigateToCreateQrCodeScreen
        )
        readQrcodeScreen(
            onNavigateUp = onNavigateUp,
            onNavigateToWebsocketUpdatesScreen = onNavigateToWebsocketUpdatesScreen
        )
        createQrcodeScreen(
            onRecreateAndNavigateToRecipesScreen = onRecreateAndNavigateToRecipeScreen
        )
        websocketsUpdatesScreen(
            onRecreateAndNavigateToRecipesScreen = onRecreateAndNavigateToRecipeScreen
        )
    }
}

fun NavController.navigationToHomeGraph(
    navOptions: NavOptions? = null
) {
    navigate(Graphs.HomeGraph, navOptions)
}