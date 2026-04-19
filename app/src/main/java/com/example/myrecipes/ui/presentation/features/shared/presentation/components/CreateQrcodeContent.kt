package com.example.myrecipes.ui.presentation.features.shared.presentation.components

import android.content.res.Configuration
import android.graphics.Bitmap
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.PeopleAlt
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myrecipes.R
import com.example.myrecipes.ui.presentation.components.state.LoadingIndicator
import com.example.myrecipes.ui.theme.RecipesEasyAppTheme
import com.example.myrecipes.ui.theme.poppinsFontFamily

@Composable
fun CreateQrcodeContent(
    modifier: Modifier = Modifier,
    paddingValues: PaddingValues,
    mutableDuration: MutableIntState,
    qrcodeBase64: Bitmap?,
    messageEvent: String,
    onClosedWebsocketSession: () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(paddingValues)
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SectionTitle()
            QrcodeSection(
                modifier = Modifier.weight(1f),
                qrcodeBase64 = qrcodeBase64,
                mutableDuration = mutableDuration,
                messageEvent = messageEvent
            )
            ButtonSection(onClosedWebsocketSession = onClosedWebsocketSession)
        }
    }
}

@Composable
private fun SectionTitle(
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth().padding(
            horizontal = 16.dp, vertical = 24.dp
        ),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.size(80.dp)
                .clip(CircleShape)
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.primary,
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.8f)
                        ),
                        start = Offset(0f, 0f),
                        end = Offset(80f, 80f)
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Outlined.PeopleAlt,
                contentDescription = "Icon People",
                tint = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.size(40.dp)
            )
        }

        Spacer(modifier = Modifier.width(20.dp))

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = stringResource(R.string.add_connection_text),
                fontFamily = poppinsFontFamily,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.titleLarge,
                overflow = TextOverflow.Ellipsis,
                maxLines = 2
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = stringResource(R.string.add_connection_description_text),
                fontFamily = poppinsFontFamily,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodyMedium,
                overflow = TextOverflow.Ellipsis,
                maxLines = 3,
                lineHeight = 24.sp
            )
        }
    }
}

@Composable
private fun QrcodeSection(
    modifier: Modifier = Modifier,
    qrcodeBase64: Bitmap?,
    mutableDuration: MutableIntState,
    messageEvent: String
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        QrcodeDisplay(qrcodeBase64 = qrcodeBase64)
        Spacer(modifier = Modifier.height(24.dp))
        TimerDisplay(mutableDuration = mutableDuration)
        Spacer(modifier = Modifier.height(16.dp))
        MessageEventSection(messageEvent = messageEvent)
    }
}

@Composable
private fun QrcodeDisplay(
    modifier: Modifier = Modifier,
    qrcodeBase64: Bitmap?
) {
    Box(
        modifier = modifier.size(240.dp).border(
            width = 2.dp,
            color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
            shape = RoundedCornerShape(12.dp)
        ).padding(12.dp),
        contentAlignment = Alignment.Center
    ) {
        if (qrcodeBase64 != null) {
            Image(
                bitmap = qrcodeBase64.asImageBitmap(),
                contentDescription = "Qr code 64",
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.size(200.dp).border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.outlineVariant,
                    shape = RoundedCornerShape(8.dp)
                )
            )
        } else {
            LoadingIndicator()
        }
    }
}

@Composable
fun TimerDisplay(
    mutableDuration: MutableIntState
) {
    val durationValue = mutableDuration.intValue

    val progress by animateFloatAsState(
        targetValue = durationValue.toFloat() / 60f,
        animationSpec = tween(durationMillis = 300),
        label = "progress"
    )

    Text(
        text = stringResource(R.string.expiration_qrcode_text),
        fontFamily = poppinsFontFamily,
        textAlign = TextAlign.Center,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        style = MaterialTheme.typography.bodyLarge
    )

    Spacer(modifier = Modifier.height(8.dp))

    Text(
        text = "$durationValue segundos",
        fontFamily = poppinsFontFamily,
        textAlign = TextAlign.Center,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
        style = MaterialTheme.typography.titleLarge
    )

    Spacer(modifier = Modifier.height(24.dp))

    LinearProgressIndicator(
        progress = {progress},
        modifier = Modifier
            .fillMaxWidth(0.6f)
            .height(8.dp)
            .clip(RoundedCornerShape(4.dp)),
        color = MaterialTheme.colorScheme.primary,
        trackColor = MaterialTheme.colorScheme.surfaceVariant
    )
}

@Composable
private fun MessageEventSection(messageEvent: String) {
    AnimatedVisibility(
        visible = messageEvent.isNotEmpty(),
        enter = fadeIn() + expandVertically(),
        exit = fadeOut() + shrinkVertically()
    ) {
        Text(
            text = messageEvent,
            fontFamily = poppinsFontFamily,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.error,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .padding(vertical = 2.dp)
                .background(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(8.dp)
                ).padding(8.dp)
        )
    }
}

@Composable
private fun ButtonSection(onClosedWebsocketSession: () -> Unit) {
    Button(
        onClick = onClosedWebsocketSession,
        modifier = Modifier.fillMaxWidth().height(56.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary
        )
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Outlined.Refresh,
                contentDescription = "Icon Refresh",
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = stringResource(R.string.cancel_operation_text),
                fontFamily = poppinsFontFamily,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun CreateQrcodeContentPreview() {
    RecipesEasyAppTheme {
        CreateQrcodeContent(
            paddingValues = PaddingValues(0.dp),
            mutableDuration = remember { mutableIntStateOf(12) },
            qrcodeBase64 = null,
            messageEvent = "Operação cancelada",
            onClosedWebsocketSession = {}
        )
    }
}
