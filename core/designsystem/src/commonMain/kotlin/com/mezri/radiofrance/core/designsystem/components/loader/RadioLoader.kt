package com.mezri.radiofrance.core.designsystem.components.loader

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.progressSemantics
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.mezri.radiofrance.core.designsystem.theme.RFTheme
import com.mezri.radiofrance.core.designsystem.theme.StationColors

@Composable
fun RadioLoader(
    color: Color,
    modifier: Modifier = Modifier,
    strokeWidth: Dp = 10.dp,
) {
    val transition = rememberInfiniteTransition(label = "radioLoader")

    val rotation by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(1400, easing = LinearEasing)),
        label = "rotation",
    )

    val sweep by transition.animateFloat(
        initialValue = 60f,
        targetValue = 115f,
        animationSpec = infiniteRepeatable(
            tween(700, easing = FastOutSlowInEasing),
            RepeatMode.Reverse,
        ),
        label = "sweep",
    )

    Canvas(modifier.progressSemantics()) {
        val stroke = strokeWidth.toPx()
        val inset = stroke / 2f
        rotate(rotation) {
            repeat(2) { index ->
                drawArc(
                    color = color,
                    startAngle = index * 180f,
                    sweepAngle = sweep,
                    useCenter = false,
                    topLeft = Offset(inset, inset),
                    size = Size(size.width - stroke, size.height - stroke),
                    style = Stroke(width = stroke, cap = StrokeCap.Butt),
                )
            }
        }
    }
}

@Preview
@Composable
private fun PreviewRadioLoader() {
    RFTheme {
        RadioLoader(color = StationColors.Mouv, modifier = Modifier.size(56.dp))
    }
}
