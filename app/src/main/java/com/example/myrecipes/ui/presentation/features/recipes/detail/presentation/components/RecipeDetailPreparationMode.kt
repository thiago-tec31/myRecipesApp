package com.example.myrecipes.ui.presentation.features.recipes.detail.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.datasource.LoremIpsum
import androidx.compose.ui.unit.dp
import com.example.myrecipes.R
import com.example.myrecipes.ui.theme.RecipesEasyAppTheme
import com.example.myrecipes.ui.theme.poppinsFontFamily

@Composable
fun RecipeDetailPreparationMode(
    modifier: Modifier = Modifier,
    preparationMode: String
) {
    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        Text(
            text = stringResource(R.string.description_mode_preparation_text),
            maxLines = 1,
            style = MaterialTheme.typography.titleMedium,
            overflow = TextOverflow.Ellipsis,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontWeight = FontWeight.Bold,
            fontFamily = poppinsFontFamily,
            modifier = Modifier.padding(start = 8.dp, top =20.dp)
        )
        Text(
            text = preparationMode,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Justify,
            fontFamily = poppinsFontFamily,
            modifier = Modifier.padding(8.dp)
                .height(200.dp)
                .verticalScroll(rememberScrollState())
        )
    }
}

@Preview(showBackground = true)
@Composable
fun RecipeDetailPreparationModePreview() {
    RecipesEasyAppTheme {
        RecipeDetailPreparationMode(
            preparationMode = LoremIpsum(100).values.first()
        )
    }
}