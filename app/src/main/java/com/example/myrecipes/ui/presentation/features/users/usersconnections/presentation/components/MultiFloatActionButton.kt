package com.example.myrecipes.ui.presentation.features.users.usersconnections.presentation.components


import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.myrecipes.R
import com.example.myrecipes.ui.presentation.features.users.usersconnections.domain.model.FabButtonItem
import com.example.myrecipes.ui.presentation.features.users.usersconnections.domain.model.FabButtonMain
import com.example.myrecipes.ui.presentation.features.users.usersconnections.domain.model.FabButtonState
import com.example.myrecipes.ui.presentation.features.users.usersconnections.domain.model.FabButtonSub
import com.example.myrecipes.ui.presentation.features.users.usersconnections.domain.model.fabButtonSub

@Composable
fun MultiFloatActionButton(
    modifier: Modifier = Modifier,
    items: List<FabButtonItem>,
    fabIcon: FabButtonMain,
    fabOption: FabButtonSub = fabButtonSub(),
    onFabItemClick: (FabButtonItem) -> Unit,
    onStateChange: (FabButtonState) -> Unit = {}
) {
    val fabState = remember { mutableStateOf<FabButtonState>(FabButtonState.Collapsed) }
    val rotation by animateFloatAsState(
        if (fabState.value == FabButtonState.Expand) {
            fabIcon.iconRotate ?: 0f
        } else {
            0f
        },
        label = stringResource(R.string.app_name)
    )

    Column(
        modifier = modifier.wrapContentSize(),
        horizontalAlignment = Alignment.End
    ) {
        AnimatedVisibility(
            visible = fabState.value.isExpanded(),
            enter = fadeIn() + expandVertically(),
            exit = fadeOut() + shrinkVertically()
        ) {
            LazyColumn(
                modifier = Modifier.wrapContentSize(),
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(15.dp)
            ) {
                items(items.size) { index ->
                    MiniFabItem(
                        item = items[index],
                        fabOption = fabOption,
                        onFabItemClick = onFabItemClick
                    )
                }
                item {}
            }
        }

        FloatingActionButton(
            onClick = {
                fabState.value = fabState.value.toggleValue()
                onStateChange(fabState.value)
            },
            contentColor = fabOption.iconTint,
            containerColor = fabOption.backgroundTint
        ) {
            Icon(
                imageVector = fabIcon.iconRes,
                contentDescription = "Icon fab Main",
                tint = fabOption.iconTint,
                modifier = Modifier.rotate(rotation)
            )
        }
    }
}