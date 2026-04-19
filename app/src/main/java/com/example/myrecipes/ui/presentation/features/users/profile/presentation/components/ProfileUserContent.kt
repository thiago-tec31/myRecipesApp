package com.example.myrecipes.ui.presentation.features.users.profile.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myrecipes.ui.presentation.components.profile.ProfileUserAvatar
import com.example.myrecipes.ui.presentation.components.state.ErrorState
import com.example.myrecipes.ui.presentation.components.state.LoadingIndicator
import com.example.myrecipes.ui.presentation.features.users.profile.presentation.state.ProfileUserState

@Composable
fun ProfileUserContent(
    modifier: Modifier = Modifier,
    uiState: ProfileUserState,
    paddingValues: PaddingValues
) {
    Column(
        modifier = modifier.fillMaxWidth()
            .padding(paddingValues).padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when {
            uiState.isLoading -> {
                LoadingIndicator()
            }
            uiState.errorMessage != null -> {
                ErrorState(message = uiState.errorMessage)
            }
            else -> {
                Spacer(modifier = Modifier.height(20.dp))
                ProfileUserAvatar(
                    modifier = Modifier
                        .size(120.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary),
                    userName = uiState.users?.name.toString()
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = uiState.users?.name.toString(),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(32.dp))
                ProfileUserInfoCard(
                    userEmail = uiState.users?.email.toString(),
                    userPhone = uiState.users?.phone.toString(),
                    userCreateAt =  uiState.users?.createAt.toString()
                )
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}