package com.example.myrecipes.ui.presentation.features.auth.login.presentation.components

import android.content.res.Configuration
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myrecipes.R
import com.example.myrecipes.ui.presentation.components.iconapp.IconApp
import com.example.myrecipes.ui.presentation.features.auth.login.presentation.state.LoginUiState
import com.example.myrecipes.ui.theme.RecipesEasyAppTheme
import com.example.myrecipes.ui.theme.poppinsFontFamily

@Composable
fun LoginContent(
    modifier: Modifier = Modifier,
    uiState: LoginUiState,
    paddingValues: PaddingValues,
    onLoginClick: () -> Unit,
    onEmailChanged: (String) -> Unit,
    onPasswordChanged: (String) -> Unit,
    onToggleVisualTransformationPassword: () -> Unit,
    onNavigateToRegisterScreen: () -> Unit
) {
    Box(
        modifier = modifier.fillMaxSize().padding(paddingValues)
    ) {
        IconApp(
            modifier = Modifier.align(Alignment.TopCenter).padding(top = 130.dp)
        )

        Column(
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp).align(Alignment.Center),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(R.string.login_text),
                    fontFamily = poppinsFontFamily,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 26.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                Text(
                    text = uiState.errorMessageLoginProcess ?: uiState.errorMessageInput.orEmpty(),
                    fontFamily = poppinsFontFamily,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            LoginContainer(
                isLoading = uiState.isLoading,
                emailValue = uiState.emailValue,
                passwordValue = uiState.passwordValue,
                buttonEnabled = uiState.isInputValue,
                isPasswordShown = uiState.isPasswordShown,
                onEmailChanged = onEmailChanged,
                onPasswordChanged = onPasswordChanged,
                onLoginButtonClick = onLoginClick,
                onToggleVisualTransformationPassword = onToggleVisualTransformationPassword,
                modifier = Modifier
                    .padding(10.dp)
                    .fillMaxWidth()
            )

            Row {
                Text(
                    text = stringResource(R.string.no_have_account_text),
                    fontSize = 16.sp,
                    fontFamily = poppinsFontFamily,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                Text(
                    text = stringResource(R.string.register_text),
                    fontSize = 16.sp,
                    fontFamily = poppinsFontFamily,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier
                        .padding(start = 5.dp)
                        .clickable { onNavigateToRegisterScreen() }
                )
            }
        }
    }
}

@Preview(showBackground = false, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun LoginContentPreview() {
    RecipesEasyAppTheme {
        LoginContent(
            paddingValues = PaddingValues(),
            uiState = LoginUiState(),
            onLoginClick = {},
            onEmailChanged = {},
            onPasswordChanged = {},
            onToggleVisualTransformationPassword = {},
            onNavigateToRegisterScreen = {}
        )
    }
}
