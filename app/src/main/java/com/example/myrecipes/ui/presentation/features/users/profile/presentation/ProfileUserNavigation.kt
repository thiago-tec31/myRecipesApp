package com.example.myrecipes.ui.presentation.features.users.profile.presentation

import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.myrecipes.ui.presentation.navigation.screens.HomeScreens

fun NavGraphBuilder.profileUserScreen(
    onNavigateUp: () -> Unit
) {
    composable<HomeScreens.ProfileScreen> {
        val viewModel: ProfileUserViewModel = hiltViewModel()
        val uiState by viewModel.uiState.collectAsStateWithLifecycle()

        ProfileUserScreen(
            uiState = uiState,
            onNavigateUp = onNavigateUp
        )
    }
}

fun NavController.navigateToProfileUserScreen() {
    navigate(HomeScreens.ProfileScreen)
}