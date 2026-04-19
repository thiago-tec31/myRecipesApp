package com.example.myrecipes.ui.presentation.features.users.usersconnections.presentation.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.myrecipes.core.domain.model.UserResponseModel

@Composable
fun UsersConnectionsItemList(
    modifier: Modifier = Modifier,
    paddingValues: PaddingValues,
    users: List<UserResponseModel>,
    dialogState: Boolean,
    onShowDialog: () -> Unit,
    onDismissDialog: () -> Unit,
    onRemoveConnection: (String) -> Unit
) {
    LazyColumn(
        modifier = modifier.fillMaxWidth().padding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        contentPadding = paddingValues,
        content = {
            items(
                items = users,
                key = { item ->
                    item.id
                }
            ) { userResponseModel ->
                UsersConnectionsItem(
                    userId = userResponseModel.id,
                    userName = userResponseModel.name,
                    userPhone = userResponseModel.phone,
                    dialogState = dialogState,
                    onShowDialog = onShowDialog,
                    onDismissDialog = onDismissDialog,
                    onRemoveConnection = onRemoveConnection
                )
            }
        }
    )
}