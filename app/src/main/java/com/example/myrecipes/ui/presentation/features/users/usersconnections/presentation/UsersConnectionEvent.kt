package com.example.myrecipes.ui.presentation.features.users.usersconnections.presentation

sealed class UsersConnectionEvent {
    data object OnShowDialog: UsersConnectionEvent()
    data object OnDismissDialog: UsersConnectionEvent()
    data class OnRemoveConnection(val userId: String): UsersConnectionEvent()
}