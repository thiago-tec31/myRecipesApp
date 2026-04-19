package com.example.myrecipes.ui.presentation.features.users.usersconnections.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.myrecipes.ui.presentation.features.users.usersconnections.domain.model.FabButtonItem
import com.example.myrecipes.ui.presentation.features.users.usersconnections.domain.model.FabButtonSub

@Composable
fun MiniFabItem(
    modifier: Modifier = Modifier,
    item: FabButtonItem,
    fabOption: FabButtonSub,
    onFabItemClick: (FabButtonItem) -> Unit
) {
    Row(
        modifier = modifier.wrapContentSize().padding(end = 10.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = item.label,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.clip(RoundedCornerShape(size = 8.dp))
                .padding(all = 8.dp)
        )
        FloatingActionButton(
            modifier = Modifier.size(40.dp),
            onClick = { onFabItemClick(item) },
            containerColor = fabOption.backgroundTint,
            contentColor = fabOption.iconTint
        ) {
            Icon(
                imageVector = item.iconRes,
                contentDescription = null,
                tint = fabOption.iconTint
            )
        }
    }
}