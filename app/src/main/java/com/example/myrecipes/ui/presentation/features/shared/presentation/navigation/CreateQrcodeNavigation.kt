package com.example.myrecipes.ui.presentation.features.shared.presentation.navigation

import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.myrecipes.ui.presentation.features.shared.presentation.CreateQrcodeViewModel
import com.example.myrecipes.ui.presentation.features.shared.presentation.screens.CreateQrCodeScreen
import com.example.myrecipes.ui.presentation.navigation.screens.HomeScreens

fun NavGraphBuilder.createQrcodeScreen(
    onRecreateAndNavigateToRecipesScreen: () -> Unit
) {
    composable<HomeScreens.CreateQrCodeScreen> {

        val viewModel: CreateQrcodeViewModel = hiltViewModel()
        val uiState by viewModel.uiState.collectAsStateWithLifecycle()
        val contentState by viewModel.contentState.collectAsStateWithLifecycle()
        val mutableDuration = viewModel.duration

        CreateQrCodeScreen(
            uiState = uiState,
            contentState = contentState,
            mutableDuration = mutableDuration,
            onRecreateAndNavigateToRecipesScreen = onRecreateAndNavigateToRecipesScreen,
            onEvent = viewModel::event
        )
    }
}

fun NavController.navigateToCreateQrCodeScreen() {
    navigate(HomeScreens.CreateQrCodeScreen)
}