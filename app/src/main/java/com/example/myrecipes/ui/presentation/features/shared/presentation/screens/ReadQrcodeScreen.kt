package com.example.myrecipes.ui.presentation.features.shared.presentation.screens

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import com.example.myrecipes.ui.presentation.components.topbar.CommonTopBar
import com.example.myrecipes.ui.presentation.features.shared.presentation.components.ReadQrcodeContent
import com.example.myrecipes.ui.presentation.features.shared.presentation.state.ReadQrcodeState
import com.example.myrecipes.ui.presentation.navigation.NavDestinationHelper

@Composable
fun ReadQrcodeScreen(
    uiState: ReadQrcodeState,
    onNavigateUp: () -> Unit,
    onScanBarcode: suspend () -> Unit,
    onNavigateToWebsocketUpdatesScreen: (qrcode: String) -> Unit
) {
    NavDestinationHelper(
        shouldNavigate = { uiState.barcodeResult.isNotEmpty() },
        destination = { onNavigateToWebsocketUpdatesScreen(uiState.barcodeResult) }
    )

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            CommonTopBar(
                title = "",
                navigationImageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                onNavigationIconButton = onNavigateUp
            )
        },
        content = { paddingValues ->
            ReadQrcodeContent(
                paddingValues = paddingValues,
                onScanBarcode = onScanBarcode
            )
        }
    )
}