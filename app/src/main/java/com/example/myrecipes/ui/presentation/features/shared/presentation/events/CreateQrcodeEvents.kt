package com.example.myrecipes.ui.presentation.features.shared.presentation.events

sealed class CreateQrcodeEvents {
    data object OnOpenConnection: CreateQrcodeEvents()
    data object OnCloseConnection: CreateQrcodeEvents()
    data class OnActionButton(val action: Boolean): CreateQrcodeEvents()
}