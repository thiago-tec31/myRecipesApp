package com.example.myrecipes.ui.presentation.features.auth.login.presentation

sealed class LoginEvent {
    data class OnEmailChanged(val value: String): LoginEvent()
    data class OnPasswordChanged(val value: String): LoginEvent()
    data object OnToggleVisualTransformationPassword: LoginEvent()
    data object OnLoginClick: LoginEvent()
}
