package com.example.myrecipes.ui.presentation.features.recipes.search.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.myrecipes.R
import com.example.myrecipes.ui.presentation.components.state.ErrorState
import com.example.myrecipes.ui.presentation.components.state.LoadingIndicator
import com.example.myrecipes.ui.presentation.features.recipes.search.presentation.state.SearchRecipesState
import com.example.myrecipes.ui.theme.poppinsFontFamily

@Composable
fun SearchRecipesContent(
    modifier: Modifier = Modifier,
    uiState: SearchRecipesState,
    onNavigateToRecipeDetailScreen: (String) -> Unit
) {
    when {
        uiState.isLoading -> {
            LoadingIndicator()
        }
        uiState.errorMessage != null -> {
            ErrorState(message = uiState.errorMessage)
        }
        uiState.isEmpty -> {
            SearchRecipesEmptyState(modifier = modifier.padding(12.dp))
        }
        uiState.recipes.isNotEmpty() -> {
            SearchRecipesItemList(
                recipes = uiState.recipes,
                onNavigateToRecipeDetail = onNavigateToRecipeDetailScreen
            )
        }
        else -> {
            Text(
                text = stringResource(R.string.search_text),
                maxLines = 2,
                style = typography.bodyMedium,
                textAlign = TextAlign.Center,
                color = colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.Bold,
                fontFamily = poppinsFontFamily,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            )
        }
    }
}