package com.example.myrecipes.ui.presentation.features.shared.presentation.state

import androidx.compose.ui.graphics.vector.ImageVector

data class WebSocketsUpdatesState(
    val message: String = "",
    val errorMessage: String = "",
    val qrCode: String? = null,
    val isLoading: Boolean = false,
    val imageVector: ImageVector? = null,
    val connectionState: Boolean = false
)