package com.example.myrecipes.ui.presentation.features.users.profile.presentation

import android.content.res.Configuration
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.myrecipes.R
import com.example.myrecipes.core.domain.model.UserResponseModel
import com.example.myrecipes.ui.presentation.components.topbar.CommonTopBar
import com.example.myrecipes.ui.presentation.features.users.profile.presentation.components.ProfileUserContent
import com.example.myrecipes.ui.presentation.features.users.profile.presentation.state.ProfileUserState
import com.example.myrecipes.ui.theme.RecipesEasyAppTheme

@Composable
fun ProfileUserScreen(
    modifier: Modifier = Modifier,
    uiState: ProfileUserState,
    onNavigateUp: () -> Unit
) {
    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            CommonTopBar(
                title = stringResource(id = R.string.profile_text),
                navigationImageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                onNavigationIconButton = onNavigateUp
            )
        },
        content = { paddingValues ->
            ProfileUserContent(
                uiState = uiState,
                paddingValues = paddingValues
            )
        }
    )
}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun ProfileUserScreenPreview() {
    RecipesEasyAppTheme {
        ProfileUserScreen(
            uiState = ProfileUserState(
                users = UserResponseModel(
                    id = "1",
                    name = "Thiago Santos",
                    email = "thiago@gmail.com",
                    phone = "81 9 9155-2222",
                    createAt = "04/02/2025"
                )
            ),
            onNavigateUp = {}
        )
    }
}

