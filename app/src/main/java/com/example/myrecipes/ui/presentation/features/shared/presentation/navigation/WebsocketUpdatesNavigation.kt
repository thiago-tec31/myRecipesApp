package com.example.myrecipes.ui.presentation.features.shared.presentation.navigation

import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.myrecipes.ui.presentation.features.shared.presentation.WebsocketUpdatesViewModel
import com.example.myrecipes.ui.presentation.features.shared.presentation.screens.WebsocketUpdatesScreen
import com.example.myrecipes.ui.presentation.navigation.screens.HomeScreens

fun NavGraphBuilder.websocketsUpdatesScreen(
    onRecreateAndNavigateToRecipesScreen: () -> Unit
) {
    composable<HomeScreens.WebSocketUpdateScreen> {
        val viewModel: WebsocketUpdatesViewModel = hiltViewModel()
        val uiState by viewModel.uiState.collectAsStateWithLifecycle()

        WebsocketUpdatesScreen(
            uiState = uiState,
            onClick = onRecreateAndNavigateToRecipesScreen,
            onEvent = viewModel::onEvent
        )
    }
}

fun NavController.navigateToWebsocketsUpdatesScreen(qrcode: String?) {
    navigate(HomeScreens.WebSocketUpdateScreen(qrcode))
}