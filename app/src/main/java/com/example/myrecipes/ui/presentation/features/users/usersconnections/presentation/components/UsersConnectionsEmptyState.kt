package com.example.myrecipes.ui.presentation.features.users.usersconnections.presentation.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.myrecipes.R
import com.example.myrecipes.ui.presentation.components.state.EmptyState

@Composable
fun UsersConnectionsEmptyState(
    modifier: Modifier = Modifier
) {
    EmptyState(
        image = painterResource(R.drawable.ic_empty_state_users_connections),
        title = stringResource(R.string.no_connections_text),
        modifier = modifier
    )
}