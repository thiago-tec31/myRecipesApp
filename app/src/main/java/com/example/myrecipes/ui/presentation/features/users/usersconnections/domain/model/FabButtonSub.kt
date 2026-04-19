package com.example.myrecipes.ui.presentation.features.users.usersconnections.domain.model

import androidx.compose.ui.graphics.Color
import com.example.myrecipes.ui.theme.DarkPrimary

interface FabButtonSub {
    val iconTint: Color
    val backgroundTint: Color
}

private class FabButtonSubImpl(
    override val iconTint: Color,
    override val backgroundTint: Color
): FabButtonSub

fun fabButtonSub(
    iconTint: Color = Color.White,
    backgroundTint: Color = DarkPrimary
): FabButtonSub = FabButtonSubImpl(iconTint, backgroundTint)