package com.example.myrecipes.ui.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.example.myrecipes.ui.presentation.features.auth.login.presentation.navigateToLoginScreen
import com.example.myrecipes.ui.presentation.features.auth.register.presentation.navigateToRegisterScreen
import com.example.myrecipes.ui.presentation.features.recipes.add_update.presentation.navigateToAddUpdateRecipeScreen
import com.example.myrecipes.ui.presentation.features.recipes.detail.presentation.navigateToRecipeDetailScreen
import com.example.myrecipes.ui.presentation.features.recipes.list.presentation.clearStackAndNavigateToRecipeScreen
import com.example.myrecipes.ui.presentation.features.recipes.list.presentation.recreateAndNavigateToRecipesScreen
import com.example.myrecipes.ui.presentation.features.recipes.search.presentation.navigateToSearchRecipesScreen
import com.example.myrecipes.ui.presentation.features.shared.presentation.navigation.navigateToCreateQrCodeScreen
import com.example.myrecipes.ui.presentation.features.shared.presentation.navigation.navigateToReadQrCodeScreen
import com.example.myrecipes.ui.presentation.features.shared.presentation.navigation.navigateToWebsocketsUpdatesScreen
import com.example.myrecipes.ui.presentation.features.users.profile.presentation.navigateToProfileUserScreen
import com.example.myrecipes.ui.presentation.features.users.usersconnections.presentation.navigateToUsersConnectionsScreen
import com.example.myrecipes.ui.presentation.navigation.graphs.authGraph
import com.example.myrecipes.ui.presentation.navigation.graphs.homeGraph
import com.example.myrecipes.ui.presentation.navigation.graphs.navigationToHomeGraph
import com.example.myrecipes.ui.presentation.navigation.screens.Graphs

@Composable
fun RootHost(
    startDestination: Graphs,
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        authGraph(
            onNavigateToHomeGraph = { navOptions ->
                navController.navigationToHomeGraph(navOptions)
            },
            onNavigateToRegisterScreen = {
                navController.navigateToRegisterScreen()
            },
            onNavigateToLoginScreen = {
                navController.navigateToLoginScreen()
            }
        )
        homeGraph(
            onNavigateUp = {
                navController.navigateUp()
            },
            onNavigateToAuthGraph = {
                navController.navigateToLoginScreen()
            },
            onNavigateToRecipeDetailScreen = {
                navController.navigateToRecipeDetailScreen(it)
            },
            onNavigateToSearchScreen = {
                navController.navigateToSearchRecipesScreen()
            },
            onNavigateToAddRecipeScreen = {
                navController.navigateToAddUpdateRecipeScreen(it)
            },
            onNavigateToProfileScreen = {
                navController.navigateToProfileUserScreen()
            },
            onNavigateToUsersConnectionsScreen = {
                navController.navigateToUsersConnectionsScreen()
            },
            onNavigateToRecipeScreen = {
                navController.clearStackAndNavigateToRecipeScreen()
            },
            onRecreateAndNavigateToRecipeScreen = {
                navController.recreateAndNavigateToRecipesScreen()
            },
            onNavigateToReadQrCodeScreen = {
                navController.navigateToReadQrCodeScreen()
            },
            onNavigateToCreateQrCodeScreen = {
                navController.navigateToCreateQrCodeScreen()
            },
            onNavigateToWebsocketUpdatesScreen = {
                navController.navigateToWebsocketsUpdatesScreen(it)
            }
        )
    }
}