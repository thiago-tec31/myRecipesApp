package com.example.myrecipes.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.rememberNavController
import com.example.myrecipes.ui.presentation.navigation.RootHost
import com.example.myrecipes.ui.theme.RecipesEasyAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        installSplashScreen().setKeepOnScreenCondition {
            viewModel.isSplashLoading.value
        }

        setContent {
            RecipesEasyAppTheme {

                val uiState by viewModel.uiState.collectAsStateWithLifecycle()

                val navController = rememberNavController()

                RootHost(
                    startDestination = uiState.startDestination,
                    navController = navController
                )
            }
        }
    }
}