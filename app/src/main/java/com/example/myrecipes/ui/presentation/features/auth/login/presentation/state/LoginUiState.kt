package com.example.myrecipes.ui.presentation.features.auth.login.presentation.state

data class LoginUiState(
    val emailValue: String = "",
    val passwordValue: String = "",
    val isLoading: Boolean = false,
    val isInputValue: Boolean = false,
    val isPasswordShown: Boolean = false,
    val errorMessageInput: String? = null,
    val isSuccessfullyLoggedIn: Boolean = false,
    val errorMessageLoginProcess: String? = null
)