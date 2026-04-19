package com.example.myrecipes.ui.presentation.components.iconapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.myrecipes.R

@Composable
fun IconApp(
    modifier: Modifier = Modifier
) {

    val icon = if (isSystemInDarkTheme()) {
        painterResource(id = R.drawable.ic_recipe_light)
    } else {
        painterResource(id = R.drawable.ic_recipe_dark)
    }

    Image(
        painter = icon,
        contentDescription = "Icone do app",
        contentScale = ContentScale.FillBounds,
        modifier = modifier.size(80.dp)
    )
}