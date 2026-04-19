package com.example.myrecipes.ui.presentation.features.recipes.list.presentation.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myrecipes.core.domain.model.RecipesResponseModel
import com.example.myrecipes.ui.presentation.components.recipes.RecipesItem
import com.example.myrecipes.ui.theme.RecipesEasyAppTheme

@Composable
fun RecipesItemList(
    modifier: Modifier = Modifier,
    recipes: List<RecipesResponseModel>,
    onNavigateToRecipeDetailScreen: (String) -> Unit
) {
    LazyColumn(
        modifier = modifier
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        contentPadding = PaddingValues(8.dp),
        content = {
            items(
                items = recipes,
                key = { item ->
                    item.id
                }
            ) { recipe ->
                RecipesItem(
                    recipe = recipe,
                    onNavigateToRecipeDetailScreen = onNavigateToRecipeDetailScreen
                )
            }
        }
    )
}

@Preview
@Composable
fun RecipesItemListPreview() {
    RecipesEasyAppTheme {
        RecipesItemList(
            recipes = listOf(
                RecipesResponseModel(
                    id = "123",
                    name = "Cachorro quente",
                    category = "Lanche",
                    ownerName = "Daniel",
                    totalIngredients = 5,
                    preparationTime = 20
                ),
                RecipesResponseModel(
                    id = "124",
                    name = "Lasanha",
                    category = "Lanche",
                    ownerName = "Daniel",
                    totalIngredients = 8,
                    preparationTime = 60
                )
            ),
            onNavigateToRecipeDetailScreen = {}
        )
    }
}