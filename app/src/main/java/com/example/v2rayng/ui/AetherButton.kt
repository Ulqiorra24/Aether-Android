package com.example.v2rayng.ui

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import com.example.v2rayng.ui.theme.LocalClassicTheme

@Composable
internal fun AetherButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = ButtonDefaults.shape,
    contentPadding: PaddingValues = ButtonDefaults.ContentPadding,
    content: @Composable RowScope.() -> Unit
) {
    val classicTheme = LocalClassicTheme.current
    val background = if (enabled && !classicTheme) {
        Modifier.clip(shape).flowingGradient(
            Color(0xFF53DFAC),
            Color(0xFFB4FFE0),
            Color(0xFF60E8D0)
        )
    } else {
        Modifier
    }
    Button(
        onClick = onClick,
        modifier = modifier.then(background),
        enabled = enabled,
        shape = shape,
        contentPadding = contentPadding,
        colors = if (classicTheme) ButtonDefaults.buttonColors() else ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            contentColor = Color(0xFF092C24)
        ),
        content = content
    )
}

@Composable
internal fun Modifier.flowingGradient(start: Color, highlight: Color, end: Color): Modifier {
    val transition = rememberInfiniteTransition(label = "Button gradient")
    val highlightPosition = transition.animateFloat(
        initialValue = 0.12f,
        targetValue = 0.88f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "Highlight position"
    )
    return drawBehind {
        drawRect(Brush.horizontalGradient(0f to start, highlightPosition.value to highlight, 1f to end))
    }
}
