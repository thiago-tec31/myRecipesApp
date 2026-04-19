package com.example.myrecipes.ui.presentation.features.shared.presentation.screens

import androidx.activity.compose.BackHandler
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircleOutline
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableIntState
import com.example.myrecipes.ui.presentation.components.state.LoadingIndicator
import com.example.myrecipes.ui.presentation.features.shared.presentation.UiState
import com.example.myrecipes.ui.presentation.features.shared.presentation.components.AcceptConnectionContent
import com.example.myrecipes.ui.presentation.features.shared.presentation.components.CreateQrcodeContent
import com.example.myrecipes.ui.presentation.features.shared.presentation.components.WebsocketsUpdatesContent
import com.example.myrecipes.ui.presentation.features.shared.presentation.events.CreateQrcodeEvents
import com.example.myrecipes.ui.presentation.features.shared.presentation.state.CreateQrcodeState

@Composable
fun CreateQrCodeScreen(
    uiState: CreateQrcodeState,
    contentState: UiState,
    mutableDuration: MutableIntState,
    onRecreateAndNavigateToRecipesScreen: () -> Unit,
    onEvent:(CreateQrcodeEvents) -> Unit
) {
    BackHandler(enabled = uiState.backHandlerState) {}

    LaunchedEffect(Unit) {
        onEvent(CreateQrcodeEvents.OnOpenConnection)
    }

    DisposableEffect(Unit) {
        onDispose {
            onEvent(CreateQrcodeEvents.OnCloseConnection)
        }
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        content = { paddingValues ->
            when(uiState.isLoading) {
                true -> {
                    LoadingIndicator(message = uiState.loadingMessage.toString())
                }
                false -> {
                    when(contentState) {
                        is UiState.DisplayingQrCode -> {
                            CreateQrcodeContent(
                                paddingValues = paddingValues,
                                mutableDuration = mutableDuration,
                                qrcodeBase64 = uiState.qrcodeBase64Bitmap,
                                messageEvent = uiState.messageResponse.orEmpty(),
                                onClosedWebsocketSession = {onEvent(CreateQrcodeEvents.OnCloseConnection)}
                            )
                        }
                        is UiState.DisplayingError -> {
                            WebsocketsUpdatesContent(
                                paddingValues = paddingValues,
                                message = uiState.messageResponse.toString(),
                                errorMessage = uiState.errorMessage.toString(),
                                imageVector = Icons.Outlined.ErrorOutline,
                                isButtonVisibility = true,
                                onClick = onRecreateAndNavigateToRecipesScreen
                            )
                        }
                        is UiState.AwaitingConnectionConfirmation -> {
                            AcceptConnectionContent(
                                paddingValues = paddingValues,
                                userName = uiState.userName,
                                onActionButton = {onEvent(CreateQrcodeEvents.OnActionButton(it))}
                            )
                        }
                        is UiState.ProcessingAcceptedConnection -> {
                            WebsocketsUpdatesContent(
                                paddingValues = paddingValues,
                                message = uiState.messageResponse.toString(),
                                errorMessage = uiState.errorMessage.toString(),
                                imageVector = Icons.Outlined.CheckCircleOutline,
                                isButtonVisibility = true,
                                onClick = onRecreateAndNavigateToRecipesScreen
                            )
                        }
                        is UiState.ProcessingRecusedConnection -> {
                            WebsocketsUpdatesContent(
                                paddingValues = paddingValues,
                                message = uiState.messageResponse.toString(),
                                errorMessage = uiState.errorMessage.toString(),
                                imageVector = Icons.Outlined.ErrorOutline,
                                isButtonVisibility = true,
                                onClick = onRecreateAndNavigateToRecipesScreen
                            )
                        }
                    }
                }
            }
        }
    )
}