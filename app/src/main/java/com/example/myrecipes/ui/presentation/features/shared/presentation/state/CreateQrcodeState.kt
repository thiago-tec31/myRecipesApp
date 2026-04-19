package com.example.myrecipes.ui.presentation.features.shared.presentation.state

import android.graphics.Bitmap
import androidx.compose.ui.graphics.vector.ImageVector

data class CreateQrcodeState(
    val userName: String? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val loadingMessage: String? = null,
    val messageResponse: String? = null,
    val userToConnectionId: String? = null,
    val imageVector: ImageVector? = null,
    val backHandlerState: Boolean = true,
    val qrcodeBase64Bitmap: Bitmap? = null
)
