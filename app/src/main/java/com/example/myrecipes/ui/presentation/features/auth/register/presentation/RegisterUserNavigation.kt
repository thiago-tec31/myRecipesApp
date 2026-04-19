package com.example.myrecipes.ui.presentation.features.auth.register.presentation

import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.myrecipes.ui.presentation.navigation.screens.AuthScreens

fun NavGraphBuilder.registerScreen(
    onNavigateToLoginScreen: () -> Unit,
) {
    composable<AuthScreens.RegisterScreen> {

        val viewModel: RegisterUserViewModel = hiltViewModel()
        val uiState by viewModel.uiState.collectAsStateWithLifecycle()
        val sideEffectFlow = viewModel.sideEffectChannel

        RegisterScreen(
            uiState = uiState,
            sideEffectFlow = sideEffectFlow,
            onEvent = { viewModel.onEvent(it) },
            onNameChanged = { viewModel.onNameInputChange(it) },
            onEmailChanged = { viewModel.onEmailInputChange(it) },
            onPhoneChanged = { viewModel.onPhoneNumberInputChange(it) },
            onPasswordChanged = { viewModel.onPasswordInputChange(it) },
            onPasswordRepeatedChanged = { viewModel.onPasswordRepeatedInputChange(it) },
            onToggleVisualTransformationPassword = { viewModel.onToggleVisualTransformationPassword() },
            onToggleVisualTransformationPasswordRepeated = { viewModel.onToggleVisualTransformationPasswordRepeated() },
            onNavigateToLoginScreen = { onNavigateToLoginScreen() },
        )
    }
}

fun NavController.navigateToRegisterScreen() {
    navigate(AuthScreens.RegisterScreen)
}

