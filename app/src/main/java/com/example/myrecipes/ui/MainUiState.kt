package com.example.myrecipes.ui

import com.example.myrecipes.ui.presentation.navigation.screens.Graphs

data class MainUiState(
    val startDestination: Graphs = Graphs.AuthGraph
)
