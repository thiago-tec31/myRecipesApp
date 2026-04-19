package com.example.myrecipes.ui.presentation.components.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myrecipes.core.util.extensions.getInitials

@Composable
fun ProfileUserAvatar(
    modifier: Modifier = Modifier,
    userName: String,
    fontSize: TextUnit = 36.sp,
    fontWeight: FontWeight = FontWeight.Bold
) {
    Box(
        modifier = modifier.size(120.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.primary),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = userName.getInitials(),
            color = MaterialTheme.colorScheme.onPrimary,
            fontSize = fontSize,
            fontWeight = fontWeight
        )
    }
}