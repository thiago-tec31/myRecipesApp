package com.example.myrecipes.ui.presentation.components.button

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myrecipes.ui.theme.RecipesEasyAppTheme
import com.example.myrecipes.ui.theme.poppinsFontFamily

@Composable
fun AuthButton(
    modifier: Modifier = Modifier,
    text: String,
    isLoading: Boolean,
    contentColor: Color,
    enabled: Boolean = true,
    onButtonClick: () -> Unit
) {
    Button(
        modifier = modifier,
        onClick = onButtonClick,
        shape = RoundedCornerShape(25.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = Color.White,
            disabledContentColor = Color.LightGray
        ),
        enabled = enabled
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                color = contentColor,
                modifier = Modifier.size(20.dp)
            )
        } else {
            Text(
                text = text,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = poppinsFontFamily,
                color = Color.White
            )
        }
    }
}

@Preview
@Composable
fun AuthButtonIsLoadingFalsePreview() {
    RecipesEasyAppTheme {
        AuthButton(
            text = "Login",
            contentColor = Color.White,
            onButtonClick = {},
            isLoading = false
        )
    }
}

@Preview
@Composable
fun AuthButtonIsLoadingTruePreview() {
    RecipesEasyAppTheme {
        AuthButton(
            text = "Login",
            contentColor = Color.White,
            onButtonClick = {},
            isLoading = true
        )
    }
}