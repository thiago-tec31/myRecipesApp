package com.example.myrecipes.ui.presentation.features.auth.login.presentation

import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.myrecipes.ui.presentation.navigation.screens.AuthScreens

fun NavGraphBuilder.loginScreen(
    onNavigateToHomeGraph: () -> Unit,
    onNavigateToRegisterScreen: () -> Unit,
) {
    composable<AuthScreens.LoginScreen> {

        val viewModel: LoginViewModel = hiltViewModel()
        val uiState by viewModel.uiState.collectAsStateWithLifecycle()
        val sideEffectFlow = viewModel.sideEffectFlow

        LoginScreen(
            uiState = uiState,
            sideEffectFlow = sideEffectFlow,
            onEvent = { viewModel.onEvent(it) },
            onNavigateToHomeGraph = onNavigateToHomeGraph,
            onNavigateToRegisterScreen = onNavigateToRegisterScreen
        )
    }
}

fun NavController.navigateToLoginScreen() {
    navigate(AuthScreens.LoginScreen) {
        popUpTo(0)
    }
}