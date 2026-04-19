package com.example.myrecipes.ui.presentation.features.users.usersconnections.presentation.state

import com.example.myrecipes.core.domain.model.UserResponseModel

data class UsersConnectionState(
    val isEmpty: Boolean = false,
    val isLoading: Boolean = false,
    val dialogState: Boolean = false,
    val errorMessage: String? = null,
    val users: List<UserResponseModel> = emptyList()
)
