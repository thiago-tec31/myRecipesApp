package com.example.myrecipes.ui.presentation.features.shared.presentation.screens

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import com.example.myrecipes.ui.presentation.components.state.LoadingIndicator
import com.example.myrecipes.ui.presentation.features.shared.presentation.components.WebsocketsUpdatesContent
import com.example.myrecipes.ui.presentation.features.shared.presentation.events.WebsocketsUpdatesEvents
import com.example.myrecipes.ui.presentation.features.shared.presentation.state.WebSocketsUpdatesState

@Composable
fun WebsocketUpdatesScreen(
    uiState: WebSocketsUpdatesState,
    onClick: () -> Unit,
    onEvent: (WebsocketsUpdatesEvents) -> Unit
) {
    LaunchedEffect(Unit) {
        onEvent(WebsocketsUpdatesEvents.OnOpenConnection)
    }

    DisposableEffect(Unit) {
        onDispose {
            onEvent(WebsocketsUpdatesEvents.OnCloseConnection)
        }
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        content = { paddingValues ->
            when(uiState.isLoading) {
                true -> {
                    LoadingIndicator(message = "Finalizando conexão! Aguarde...")
                }
                false -> {
                    WebsocketsUpdatesContent(
                        message = uiState.message,
                        errorMessage = uiState.errorMessage,
                        paddingValues = paddingValues,
                        imageVector = uiState.imageVector,
                        isButtonVisibility = uiState.connectionState || uiState.errorMessage.isNotEmpty(),
                        onClick = onClick
                    )
                }
            }
        }
    )
}