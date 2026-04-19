package com.example.myrecipes.ui.presentation.navigation.graphs

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.navOptions
import androidx.navigation.navigation
import com.example.myrecipes.ui.presentation.features.auth.login.presentation.loginScreen
import com.example.myrecipes.ui.presentation.features.auth.register.presentation.registerScreen
import com.example.myrecipes.ui.presentation.navigation.screens.AuthScreens
import com.example.myrecipes.ui.presentation.navigation.screens.Graphs

fun NavGraphBuilder.authGraph(
    onNavigateToHomeGraph: (NavOptions) -> Unit,
    onNavigateToLoginScreen: () -> Unit,
    onNavigateToRegisterScreen: () -> Unit,
) {
    navigation<Graphs.AuthGraph>(
        startDestination = AuthScreens.LoginScreen
    ) {
        loginScreen(
            onNavigateToHomeGraph = {
                onNavigateToHomeGraph(navOptions {
                    popUpTo(Graphs.AuthGraph)
                })
            },
            onNavigateToRegisterScreen = onNavigateToRegisterScreen
        )
        registerScreen(
            onNavigateToLoginScreen = onNavigateToLoginScreen
        )
    }
}