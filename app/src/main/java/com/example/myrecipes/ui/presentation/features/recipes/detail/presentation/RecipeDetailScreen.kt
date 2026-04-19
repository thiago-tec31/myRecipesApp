package com.example.myrecipes.ui.presentation.features.recipes.detail.presentation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.myrecipes.R
import com.example.myrecipes.core.domain.model.IngredientsModel
import com.example.myrecipes.core.domain.model.RecipeDetailModel
import com.example.myrecipes.core.sideeffects.SideEffect
import com.example.myrecipes.core.util.SingleEventEffect
import com.example.myrecipes.core.util.extensions.toast
import com.example.myrecipes.ui.presentation.components.dialog.ActionDialog
import com.example.myrecipes.ui.presentation.components.topbar.CommonTopBar
import com.example.myrecipes.ui.presentation.features.recipes.detail.presentation.components.RecipeDetailContent
import com.example.myrecipes.ui.presentation.features.recipes.detail.presentation.state.RecipeDetailState
import com.example.myrecipes.ui.presentation.navigation.NavDestinationHelper
import com.example.myrecipes.ui.theme.RecipesEasyAppTheme
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow

@Composable
fun RecipeDetailScreen(
    modifier: Modifier = Modifier,
    uiState: RecipeDetailState,
    sideEffectFlow: Flow<SideEffect>,
    onNavigateUp: () -> Unit,
    onNavigateToRecipesScreen: () -> Unit,
    onNavigateToAddUpdateRecipeScreen: (String?) -> Unit,
    onEvent: (RecipeDetailEvent) -> Unit
) {
    val context = LocalContext.current

    SingleEventEffect(sideEffectFlow = sideEffectFlow) { sideEffect ->
        when (sideEffect) {
            is SideEffect.ShowToast -> context.toast(sideEffect.message)
        }
    }

    NavDestinationHelper(
        shouldNavigate = { uiState.successfullyDeletedRecipe },
        destination = { onNavigateToRecipesScreen() }
    )

    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            CommonTopBar(
                title = stringResource(R.string.detail_recipe_text),
                navigationImageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                onNavigationIconButton = { onNavigateUp() },
                actions = {
                    IconButton(
                        onClick = { onNavigateToAddUpdateRecipeScreen(uiState.recipeDetailModel?.id.toString()) }
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Edit,
                            contentDescription = "Edit icon",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(
                        onClick = { onEvent(RecipeDetailEvent.OnShowDialog) }
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.DeleteOutline,
                            contentDescription = "Delete icon",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            )
        },
        content = { paddingValues ->
            RecipeDetailContent(
                paddingValues = paddingValues,
                isLoading = uiState.isLoading,
                errorMessage = uiState.errorMessage,
                recipeDetailModel = uiState.recipeDetailModel
            )
        }
    )
    if (uiState.dialogState) {
        ActionDialog(
            title = stringResource(R.string.dialog_details_recipe_text),
            description = stringResource(R.string.dialog_details_recipe_description_text),
            onDismiss = { onEvent(RecipeDetailEvent.OnDismissDialog) },
            onButtonConfirm = { onEvent(RecipeDetailEvent.OnDeleteRecipe(uiState.recipeDetailModel?.id.toString())) }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun RecipeDetailScreenPreview() {
    RecipesEasyAppTheme {
        RecipeDetailScreen(
            uiState = RecipeDetailState(
                recipeDetailModel = RecipeDetailModel(
                    id = "1",
                    name = "Bolo Simples e Fofinho",
                    category = "Sobremesas",
                    preparationTime = "45 minutos",
                    preparationMode = "1. Misture os ingredientes secos.\n" +
                            "2. Adicione os ovos, leite e manteiga derretida.\n" +
                            "3. Mexa bem até formar uma massa homogênea.\n" +
                            "4. Adicione o fermento e misture suavemente.\n" +
                            "5. Despeje em uma forma untada e asse a 180°C por 35 minutos.",
                    createAt = "2025-03-10",
                    ingredients = listOf(
                        IngredientsModel(id = "1", name = "Farinha de trigo", quantity = "250g"),
                        IngredientsModel(id = "2", name = "Leite", quantity = "200ml"),
                        IngredientsModel(id = "3", name = "Ovos", quantity = "2 unidades"),
                        IngredientsModel(id = "4", name = "Manteiga", quantity = "50g"),
                        IngredientsModel(id = "5", name = "Açúcar", quantity = "100g"),
                        IngredientsModel(id = "6", name = "Fermento em pó", quantity = "1 colher de sopa")
                    )
                )
            ),
            sideEffectFlow = emptyFlow(),
            onNavigateUp = {},
            onNavigateToRecipesScreen = {},
            onNavigateToAddUpdateRecipeScreen = {},
            onEvent = {}
        )
    }

}