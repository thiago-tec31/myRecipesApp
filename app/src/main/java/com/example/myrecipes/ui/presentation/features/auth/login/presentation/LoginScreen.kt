package com.example.myrecipes.ui.presentation.features.auth.login.presentation

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import com.example.myrecipes.core.sideeffects.SideEffect
import com.example.myrecipes.core.util.SingleEventEffect
import com.example.myrecipes.core.util.extensions.toast
import com.example.myrecipes.ui.presentation.features.auth.login.presentation.components.LoginContent
import com.example.myrecipes.ui.presentation.features.auth.login.presentation.state.LoginUiState
import com.example.myrecipes.ui.presentation.navigation.NavDestinationHelper
import kotlinx.coroutines.flow.Flow

@Composable
fun LoginScreen(
    uiState: LoginUiState,
    sideEffectFlow: Flow<SideEffect>,
    onEvent: (LoginEvent) -> Unit,
    onNavigateToRegisterScreen: () -> Unit,
    onNavigateToHomeGraph: () -> Unit
) {
    val context = LocalContext.current

    SingleEventEffect(sideEffectFlow = sideEffectFlow) { sideEffect ->
        when(sideEffect) {
            is SideEffect.ShowToast -> {
                context.toast(sideEffect.message)
            }
        }
    }

    NavDestinationHelper(
        shouldNavigate = {
            uiState.isSuccessfullyLoggedIn
        },
        destination = {
            onNavigateToHomeGraph()
        }
    )

    Scaffold(
        content = { paddingValues ->
            LoginContent(
                paddingValues = paddingValues,
                uiState = uiState,
                onLoginClick = { onEvent(LoginEvent.OnLoginClick) },
                onEmailChanged = { onEvent(LoginEvent.OnEmailChanged(it)) },
                onPasswordChanged = { onEvent(LoginEvent.OnPasswordChanged(it)) },
                onToggleVisualTransformationPassword = { onEvent(LoginEvent.OnToggleVisualTransformationPassword) },
                onNavigateToRegisterScreen = onNavigateToRegisterScreen
            )
        }
    )
}