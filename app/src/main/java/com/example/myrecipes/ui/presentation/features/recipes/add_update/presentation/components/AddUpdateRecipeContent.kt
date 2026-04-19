package com.example.myrecipes.ui.presentation.features.recipes.add_update.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.EmojiFoodBeverage
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myrecipes.R
import com.example.myrecipes.core.domain.model.IngredientsModel
import com.example.myrecipes.ui.presentation.components.state.ErrorState
import com.example.myrecipes.ui.presentation.components.state.LoadingIndicator
import com.example.myrecipes.ui.presentation.components.textfield.TextEntryModule
import com.example.myrecipes.ui.theme.RecipesEasyAppTheme
import com.example.myrecipes.ui.theme.poppinsFontFamily

@Composable
fun AddUpdateRecipeContent(
    modifier: Modifier = Modifier,
    paddingValues: PaddingValues,
    nameValue: String,
    preparationModeValue: String,
    preparationTimeValue: String,
    categoryValue: String,
    ingredients: MutableList<IngredientsModel>,
    isLoading: Boolean,
    errorMessageInput: String?,
    errorMessageRegisterProcess: String?,
    onNameValueChange: (String) -> Unit,
    onCategoryValueChange: (String) -> Unit,
    onPreparationTimeValueChange: (String) -> Unit,
    onPreparationModeValueChange: (String) -> Unit,
    onOpenDialog: () -> Unit,
    onRemoveIngredient: (IngredientsModel) -> Unit,
) {
    when {
        isLoading -> {
            LoadingIndicator()
        }

        errorMessageRegisterProcess != null -> {
            ErrorState(message = errorMessageRegisterProcess)
        }

        else -> {
            Column(
                modifier = modifier.fillMaxWidth().padding(paddingValues),
                verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (!errorMessageInput.isNullOrEmpty()) {
                    Text(
                        text = errorMessageInput,
                        maxLines = 2,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        overflow = TextOverflow.Ellipsis,
                        fontFamily = poppinsFontFamily,
                        textAlign = TextAlign.Justify,
                        modifier = Modifier.padding(start = 8.dp, end = 8.dp, top = 8.dp)
                    )
                }

                Column(
                    modifier = Modifier.fillMaxWidth().padding(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    TextEntryModule(
                        description = stringResource(id = R.string.description_name_recipe_text),
                        hint = stringResource(id = R.string.hint_name_recipe_text),
                        leadingIcon = Icons.Outlined.EmojiFoodBeverage,
                        textValue = nameValue,
                        textColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        cursorColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        onValueChanged = onNameValueChange,
                    )
                    TextEntryModule(
                        description = stringResource(id = R.string.description_time_preparation_text),
                        hint = stringResource(id = R.string.hint_time_preparation_text),
                        leadingIcon = Icons.Outlined.Timer,
                        textValue = preparationTimeValue,
                        textColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        cursorColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        keyboardType = KeyboardType.Number,
                        onValueChanged = onPreparationTimeValueChange,
                    )
                    CategoryDropDown(
                        selectedText = categoryValue,
                        categories = stringArrayResource(id = R.array.categories),
                        onValueChange = onCategoryValueChange
                    )
                    TextEntryModule(
                        description = stringResource(id = R.string.description_mode_preparation_text),
                        hint = stringResource(id = R.string.hint_mode_preparation_text),
                        leadingIcon = Icons.Outlined.Description,
                        textValue = preparationModeValue,
                        textColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        cursorColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        onValueChanged = onPreparationModeValueChange,
                        modifier = Modifier.heightIn(min = 200.dp)
                    )
                    IngredientItemList(
                        onOpenDialog = onOpenDialog,
                        ingredients = ingredients,
                        onRemoveIngredient = onRemoveIngredient
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AddUpdateRecipeContentPreview() {
    RecipesEasyAppTheme {
        AddUpdateRecipeContent(
            paddingValues = PaddingValues(8.dp),
            nameValue = "Bolo de Chocolate",
            isLoading = false,
            errorMessageInput = null,
            errorMessageRegisterProcess = null,
            ingredients = mutableListOf(
                IngredientsModel("1", "Farinha", "2 xícaras"),
                IngredientsModel("2", "Ovos", "3 unidades"),
                IngredientsModel("3", "Açúcar", "1 xícara")
            ),
            categoryValue = "Sobremesa",
            preparationTimeValue = "45 minutos",
            preparationModeValue = "Misture os ingredientes e asse por 40 minutos a 180ºC.",
            onNameValueChange = {},
            onCategoryValueChange = {},
            onPreparationTimeValueChange = {},
            onPreparationModeValueChange = {},
            onOpenDialog = {},
            onRemoveIngredient = {}
        )
    }
}