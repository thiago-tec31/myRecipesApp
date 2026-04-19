package com.example.myrecipes.ui.presentation.features.shared.presentation.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector

@Composable
fun WebsocketsUpdatesContent(
    modifier: Modifier = Modifier,
    paddingValues: PaddingValues,
    message: String?,
    errorMessage: String = "",
    imageVector: ImageVector?,
    isButtonVisibility: Boolean,
    onClick: () -> Unit
) {
    WebsocketsUpdatesItem(
        modifier = modifier
            .fillMaxSize()
            .padding(paddingValues),
        message = if (message.isNullOrEmpty()) errorMessage else message,
        imageVector = imageVector,
        isButtonVisibility = isButtonVisibility,
        onClick = onClick
    )
}