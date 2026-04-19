package com.example.myrecipes.ui.presentation.features.shared.presentation.navigation

import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.myrecipes.ui.presentation.features.shared.presentation.ReadQrcodeViewModel
import com.example.myrecipes.ui.presentation.features.shared.presentation.screens.ReadQrcodeScreen
import com.example.myrecipes.ui.presentation.navigation.screens.HomeScreens

fun NavGraphBuilder.readQrcodeScreen(
    onNavigateUp: () -> Unit,
    onNavigateToWebsocketUpdatesScreen: (qrcode: String) -> Unit
) {
    composable<HomeScreens.ReadQrCodeScreen> {

        val viewModel: ReadQrcodeViewModel = hiltViewModel()
        val uiState by viewModel.uiState.collectAsStateWithLifecycle()

        ReadQrcodeScreen(
            uiState = uiState,
            onNavigateUp = onNavigateUp,
            onScanBarcode = { viewModel.startScanning() },
            onNavigateToWebsocketUpdatesScreen = onNavigateToWebsocketUpdatesScreen
        )
    }
}

fun NavController.navigateToReadQrCodeScreen() {
    navigate(HomeScreens.ReadQrCodeScreen)
}