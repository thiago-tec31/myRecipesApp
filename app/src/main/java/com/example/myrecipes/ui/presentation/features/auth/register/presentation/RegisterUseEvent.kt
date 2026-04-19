package com.example.myrecipes.ui.presentation.features.auth.register.presentation

sealed class RegisterUseEvent {
    data object OnRegisterClick: RegisterUseEvent()
}