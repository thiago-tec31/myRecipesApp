package com.example.myrecipes.ui.presentation.components.topbar

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.ArrowCircleLeft
import androidx.compose.material.icons.outlined.Save
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import com.example.myrecipes.ui.theme.RecipesEasyAppTheme
import com.example.myrecipes.ui.theme.poppinsFontFamily

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommonTopBar(
    modifier: Modifier = Modifier,
    title: String,
    enable: Boolean = true,
    actionImageVector: ImageVector? = null,
    navigationImageVector: ImageVector? = null,
    contentDescription: String? = null,
    onActionIconButton: () -> Unit = {},
    onNavigationIconButton: () -> Unit = {},
    actions: @Composable RowScope.() -> Unit = {
        if (actionImageVector != null) {
            IconButton(
                onClick = { onActionIconButton() },
                enabled = enable
            ) {
                Icon(
                    imageVector = actionImageVector,
                    contentDescription = contentDescription,
                    tint = if (enable) MaterialTheme.colorScheme.onSurfaceVariant else Color.Transparent
                )
            }
        }
    }
) {
    TopAppBar(
        modifier = modifier,
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.background
        ),
        title = {
            Text(
                text = title,
                maxLines = 1,
                fontFamily = poppinsFontFamily,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        },
        actions = actions,
        navigationIcon = {
            if (navigationImageVector != null) {
                IconButton(
                    onClick = { onNavigationIconButton() },
                    enabled = enable
                ) {
                    Icon(
                        imageVector = navigationImageVector,
                        contentDescription = contentDescription,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    )
}

@Preview
@Composable
fun CommonTopBarPreview() {
    RecipesEasyAppTheme {
        CommonTopBar(
            title = "Olá João",
            enable = true,
            actionImageVector = Icons.Outlined.Save,
            navigationImageVector = Icons.AutoMirrored.Outlined.ArrowBack,
        )
    }
}
