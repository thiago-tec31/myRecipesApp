package com.example.myrecipes.ui.presentation.features.users.usersconnections.presentation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.CameraAlt
import androidx.compose.material.icons.outlined.QrCode
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.myrecipes.R
import com.example.myrecipes.core.domain.model.UserResponseModel
import com.example.myrecipes.core.sideeffects.SideEffect
import com.example.myrecipes.core.util.SingleEventEffect
import com.example.myrecipes.core.util.extensions.toast
import com.example.myrecipes.ui.presentation.components.topbar.CommonTopBar
import com.example.myrecipes.ui.presentation.features.users.usersconnections.domain.model.FabButtonItem
import com.example.myrecipes.ui.presentation.features.users.usersconnections.domain.model.fabButtonMain
import com.example.myrecipes.ui.presentation.features.users.usersconnections.presentation.components.MultiFloatActionButton
import com.example.myrecipes.ui.presentation.features.users.usersconnections.presentation.components.UsersConnectionsContent
import com.example.myrecipes.ui.presentation.features.users.usersconnections.presentation.state.UsersConnectionState
import com.example.myrecipes.ui.theme.RecipesEasyAppTheme
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow

@Composable
fun UsersConnectionsScreen(
    modifier: Modifier = Modifier,
    uiState: UsersConnectionState,
    sideEffectFlow: Flow<SideEffect>,
    onNavigateUp: () -> Unit,
    onNavigateToReadQrCodeScreen: () -> Unit,
    onNavigateToCreateQrCodeScreen: () -> Unit,
    onEvent: (UsersConnectionEvent) -> Unit
) {
    val context = LocalContext.current

    SingleEventEffect(sideEffectFlow = sideEffectFlow) { sideEffect ->
        when(sideEffect) {
            is SideEffect.ShowToast -> context.toast(sideEffect.message)
        }
    }

    Scaffold(
        modifier = modifier,
        contentColor = MaterialTheme.colorScheme.background,
        topBar = {
            CommonTopBar(
                title = stringResource(R.string.my_connections_text),
                navigationImageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                onNavigationIconButton = onNavigateUp
            )
        },
        floatingActionButton = {
            MultiFloatActionButton(
                items = listOf(
                    FabButtonItem(
                        id = 1,
                        iconRes = Icons.Outlined.QrCode,
                        label = stringResource(R.string.generation_qrcode_text)
                    ),
                    FabButtonItem(
                        id = 2,
                        iconRes = Icons.Outlined.CameraAlt,
                        label = stringResource(R.string.read_qrcode_text)
                    )
                ),
                fabIcon = fabButtonMain(),
                onFabItemClick = { fabButtonItem ->
                    if (fabButtonItem.id == 1) {
                        onNavigateToCreateQrCodeScreen()
                    } else {
                        onNavigateToReadQrCodeScreen()
                    }
                }
            )
        },
        content = { paddingValues ->
            UsersConnectionsContent(
                paddingValues = paddingValues,
                isEmpty = uiState.isEmpty,
                isLoading = uiState.isLoading,
                dialogState = uiState.dialogState,
                errorMessage = uiState.errorMessage,
                users = uiState.users,
                onShowDialog = {onEvent(UsersConnectionEvent.OnShowDialog)},
                onDismissDialog = {onEvent(UsersConnectionEvent.OnDismissDialog)},
                onRemoveConnection = {onEvent(UsersConnectionEvent.OnRemoveConnection(it))}
            )
        }
    )
}

@Preview(showBackground = true)
@Composable
fun UsersConnectionsScreenPreview() {
    RecipesEasyAppTheme {
        UsersConnectionsScreen(
            uiState = UsersConnectionState(
                users = listOf(
                    UserResponseModel(
                        id = "1",
                        name = "Daniel Lopes",
                        email = "daniel@gmail.com",
                        phone = "81 9 9999-9999",
                        createAt = "10/08/2025"
                    ),
                    UserResponseModel(
                        id = "2",
                        name = "Amanda Oliveira",
                        email = "amanda@gmail.com",
                        phone = "81 9 9155-9999",
                        createAt = "09/08/2025"
                    )
                )
            ),
            onEvent = {},
            onNavigateUp = {},
            onNavigateToReadQrCodeScreen = {},
            onNavigateToCreateQrCodeScreen = {},
            sideEffectFlow = emptyFlow()
        )
    }
}