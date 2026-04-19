package com.example.myrecipes.ui.presentation.features.users.usersconnections.domain.model

sealed class FabButtonState {
    data object Collapsed: FabButtonState()
    data object Expand: FabButtonState()

    fun isExpanded() = this == Expand

    fun toggleValue() = if (isExpanded()) {
        Collapsed
    } else {
        Expand
    }
}
