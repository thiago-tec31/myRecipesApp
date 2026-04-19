package com.example.myrecipes.ui.presentation.features.users.usersconnections.presentation

import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.myrecipes.ui.presentation.navigation.screens.HomeScreens

fun NavGraphBuilder.usersConnectionsScreen(
    onNavigateUp: () -> Unit,
    onNavigateToReadQrCodeScreen: () -> Unit,
    onNavigateToCreateQrCodeScreen: () -> Unit
) {
    composable<HomeScreens.UsersConnectionsScreen> {
        val viewModel: UsersConnectionsViewModel = hiltViewModel()
        val uiState by viewModel.uiState.collectAsStateWithLifecycle()
        val sideEffectFlow = viewModel.sideEffectChannel

        UsersConnectionsScreen(
            uiState = uiState,
            sideEffectFlow = sideEffectFlow,
            onNavigateUp = onNavigateUp,
            onNavigateToReadQrCodeScreen = onNavigateToReadQrCodeScreen,
            onNavigateToCreateQrCodeScreen = onNavigateToCreateQrCodeScreen,
            onEvent = { viewModel.event(it) }
        )
    }
}

fun NavController.navigateToUsersConnectionsScreen() {
    navigate(HomeScreens.UsersConnectionsScreen)
}