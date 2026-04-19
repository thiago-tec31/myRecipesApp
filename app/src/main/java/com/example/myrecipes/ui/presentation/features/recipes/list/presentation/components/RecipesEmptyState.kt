package com.example.myrecipes.ui.presentation.features.recipes.list.presentation.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.myrecipes.R
import com.example.myrecipes.ui.presentation.components.state.EmptyState

@Composable
fun RecipesEmptyState(
    modifier: Modifier = Modifier
) {
    EmptyState(
        image = painterResource(R.drawable.ic_empty_state_recipes),
        title = stringResource(R.string.empty_recipe_text),
        modifier = modifier
    )
}