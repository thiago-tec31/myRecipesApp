package com.example.myrecipes.ui.presentation.features.users.usersconnections.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.RemoveCircle
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myrecipes.R
import com.example.myrecipes.ui.presentation.components.dialog.ActionDialog
import com.example.myrecipes.ui.presentation.components.profile.ProfileUserAvatar

@Composable
fun UsersConnectionsItem(
    modifier: Modifier = Modifier,
    userId: String,
    userName: String,
    userPhone: String,
    dialogState: Boolean,
    onShowDialog: () -> Unit,
    onDismissDialog: () -> Unit,
    onRemoveConnection: (String) -> Unit
) {
    ElevatedCard(
        modifier = modifier.fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.background)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ProfileUserAvatar(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.8f)),
                userName = userName,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(Modifier.width(16.dp))
            UsersConnectionsInfo(
                modifier = Modifier.weight(1f),
                userName = userName,
                userPhone = userPhone
            )
            IconButton(
                modifier = Modifier.size(40.dp).clip(CircleShape),
                onClick = onShowDialog
            ) {
                Icon(
                    imageVector = Icons.Outlined.RemoveCircle,
                    contentDescription = "Remove Connection",
                    tint = MaterialTheme.colorScheme.error,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }

    if (dialogState) {
        ActionDialog(
            title = stringResource(R.string.dialog_users_connection_text),
            description = stringResource(R.string.dialog_users_connection_description_text),
            onDismiss = onDismissDialog,
            onButtonConfirm = { onRemoveConnection(userId) }
        )
    }
}