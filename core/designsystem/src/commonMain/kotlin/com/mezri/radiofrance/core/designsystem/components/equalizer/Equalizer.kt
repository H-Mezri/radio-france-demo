package com.mezri.radiofrance.core.designsystem.components.equalizer

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.StartOffset
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mezri.radiofrance.core.designsystem.theme.RFTheme
import com.mezri.radiofrance.core.designsystem.theme.StationColors

private const val MIN_BAR_HEIGHT = 0.3f
private const val MAX_BAR_HEIGHT = 1f

private val BAR_RHYTHMS = listOf(500 to 0, 650 to 150, 420 to 300)

@Composable
fun Equalizer(color: Color, modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition(label = "equalizer")
    val barHeights = BAR_RHYTHMS.map { [duration, offset] ->
        transition.animateFloat(
            initialValue = MIN_BAR_HEIGHT,
            targetValue = MAX_BAR_HEIGHT,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = duration, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse,
                initialStartOffset = StartOffset(offset),
            ),
            label = "bar$offset",
        )
    }

    val barPath = remember { Path() }

    Canvas(modifier = modifier) {
        val barWidth = size.width / (barHeights.size * 2 - 1)
        val topCorner = CornerRadius(barWidth / 2f)
        barHeights.forEachIndexed { index, heightRatio ->
            val left = index * 2 * barWidth
            barPath.reset()
            barPath.addRoundRect(
                RoundRect(
                    left = left,
                    top = size.height * (1f - heightRatio.value),
                    right = left + barWidth,
                    bottom = size.height,
                    topLeftCornerRadius = topCorner,
                    topRightCornerRadius = topCorner,
                    bottomRightCornerRadius = CornerRadius.Zero,
                    bottomLeftCornerRadius = CornerRadius.Zero,
                ),
            )
            drawPath(path = barPath, color = color)
        }
    }
}

@Preview
@Composable
private fun PreviewEqualizer() {
    RFTheme {
        Equalizer(color = StationColors.Mouv, modifier = Modifier.size(20.dp))
    }
}
