package com.example.myrecipes.ui.presentation.features.users.usersconnections.domain.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.List
import androidx.compose.ui.graphics.vector.ImageVector

interface FabButtonMain {
    val iconRes: ImageVector
    val iconRotate: Float?
}

private class FabButtonMainImpl(
    override val iconRes: ImageVector,
    override val iconRotate: Float?
): FabButtonMain

fun fabButtonMain(
    iconRes: ImageVector = Icons.AutoMirrored.Outlined.List,
    iconRotate: Float = 90f
): FabButtonMain = FabButtonMainImpl(iconRes, iconRotate)