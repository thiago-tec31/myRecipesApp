package com.example.myrecipes.ui.presentation.features.users.profile.presentation.state

import com.example.myrecipes.core.domain.model.UserResponseModel

data class ProfileUserState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val users: UserResponseModel? = null
)
