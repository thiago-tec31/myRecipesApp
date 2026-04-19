package com.example.myrecipes.ui.presentation.features.recipes.list.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myrecipes.core.domain.model.RecipesResponseModel
import com.example.myrecipes.ui.presentation.components.state.ErrorState
import com.example.myrecipes.ui.presentation.components.state.LoadingIndicator
import com.example.myrecipes.ui.theme.RecipesEasyAppTheme

@Composable
fun RecipesContent(
    modifier: Modifier = Modifier,
    isEmpty: Boolean,
    isLoading: Boolean,
    errorMessage: String?,
    selectedCategory: Int?,
    onSelectedCategory: (Int?) -> Unit,
    recipes: List<RecipesResponseModel>,
    onNavigateToRecipeDetailScreen: (String) -> Unit
) {
    val categories = rememberCategories()
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when {
            isLoading -> LoadingIndicator()

            errorMessage != null -> {
                ErrorState(message = errorMessage)
            }

            isEmpty -> {
                CategoryFilterChipList(
                    categories = categories,
                    selectedCategory = selectedCategory,
                    onSelectedCategory = onSelectedCategory
                )
                RecipesEmptyState(modifier = Modifier.padding(12.dp))
            }

            else -> {
                CategoryFilterChipList(
                    categories = categories,
                    selectedCategory = selectedCategory,
                    onSelectedCategory = onSelectedCategory
                )
                RecipesItemList(
                    recipes = recipes,
                    onNavigateToRecipeDetailScreen = onNavigateToRecipeDetailScreen
                )
            }
        }
    }
}

@Preview
@Composable
fun ListRecipeContentPreview() {
    RecipesEasyAppTheme {
        RecipesContent(
            isEmpty = false,
            isLoading = false,
            errorMessage = null,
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
            selectedCategory = null,
            onSelectedCategory = {},
            onNavigateToRecipeDetailScreen = {}
        )
    }
}