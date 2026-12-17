package com.mezri.radiofrance.core.designsystem.components.bg

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.mezri.radiofrance.core.designsystem.theme.RFTheme
import com.mezri.radiofrance.core.designsystem.theme.StationColors

@Composable
fun HaloBackground(
    modifier: Modifier = Modifier,
    haloColor: Color,
    content: @Composable BoxScope.() -> Unit,
) {
    val color by animateColorAsState(
        targetValue = haloColor,
        animationSpec = tween(durationMillis = 600),
        label = "haloColor",
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .drawBehind {
                drawRect(
                    brush = Brush.radialGradient(
                        0f to color.copy(alpha = 0.42f),
                        0.55f to color.copy(alpha = 0.12f),
                        1f to Color.Transparent,
                        center = Offset(size.width / 2f, size.height * 0.07f),
                        radius = size.width * 0.75f,
                    ),
                )
            },
        content = content,
    )
}

@Preview
@Composable
private fun PreviewHaloBackground() {
    RFTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = RFTheme.colors.background) {
            HaloBackground(haloColor = StationColors.Mouv) {}
        }
    }
}