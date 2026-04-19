package com.example.myrecipes.ui.presentation.features.shared.presentation.events

sealed class WebsocketsUpdatesEvents {
    data object OnOpenConnection: WebsocketsUpdatesEvents()
    data object OnCloseConnection: WebsocketsUpdatesEvents()
}