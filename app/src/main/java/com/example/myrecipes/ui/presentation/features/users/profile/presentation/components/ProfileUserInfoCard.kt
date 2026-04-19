package com.example.myrecipes.ui.presentation.features.users.profile.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun ProfileUserInfoCard(
    modifier: Modifier = Modifier,
    userEmail: String,
    userPhone: String,
    userCreateAt: String
) {
    ElevatedCard(
        modifier = modifier.fillMaxWidth()
            .padding(horizontal = 16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.background
        )
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp)
        ) {
            ProfileUserInfoRow(
                icon = Icons.Outlined.Email,
                title = "Email",
                value = userEmail
            )
            HorizontalDivider(
                modifier = Modifier.padding(vertical = 12.dp),
                color = MaterialTheme.colorScheme.outlineVariant
            )
            ProfileUserInfoRow(
                icon = Icons.Outlined.Phone,
                title = "Telefone",
                value = userPhone
            )
            HorizontalDivider(
                modifier = Modifier.padding(vertical = 12.dp),
                color = MaterialTheme.colorScheme.outlineVariant
            )
            ProfileUserInfoRow(
                icon = Icons.Outlined.DateRange,
                title = "Criado em",
                value = userCreateAt
            )
        }
    }
}