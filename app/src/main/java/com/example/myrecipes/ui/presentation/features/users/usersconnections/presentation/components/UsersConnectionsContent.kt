package com.example.myrecipes.ui.presentation.features.users.usersconnections.presentation.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myrecipes.core.domain.model.UserResponseModel
import com.example.myrecipes.ui.presentation.components.state.ErrorState
import com.example.myrecipes.ui.presentation.components.state.LoadingIndicator

@Composable
fun UsersConnectionsContent(
    modifier: Modifier = Modifier,
    paddingValues: PaddingValues,
    isEmpty: Boolean,
    isLoading: Boolean,
    errorMessage: String?,
    users: List<UserResponseModel>,
    dialogState: Boolean,
    onShowDialog: () -> Unit,
    onDismissDialog: () -> Unit,
    onRemoveConnection: (String) -> Unit
) {
    when {
        isLoading -> {
            LoadingIndicator()
        }
        isEmpty -> {
            UsersConnectionsEmptyState(modifier = Modifier.padding(12.dp))
        }
        errorMessage != null -> {
            ErrorState(message = errorMessage)
        }

        else -> {
            UsersConnectionsItemList(
                paddingValues = paddingValues,
                dialogState = dialogState,
                users = users,
                onShowDialog = onShowDialog,
                onDismissDialog = onDismissDialog,
                onRemoveConnection = onRemoveConnection
            )
        }
    }
}