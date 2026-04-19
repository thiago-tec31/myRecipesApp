package com.example.myrecipes.ui.presentation.features.shared.domain.model

import io.ktor.websocket.CloseReason

sealed class SocketEvent {
    data object ConnectionOpened : SocketEvent()
    data class ConnectionClosed(val closeReason: CloseReason?): SocketEvent()
    data object RetryingToConnect : SocketEvent()
    data class ConnectionError(val throwable: Throwable) : SocketEvent()
}