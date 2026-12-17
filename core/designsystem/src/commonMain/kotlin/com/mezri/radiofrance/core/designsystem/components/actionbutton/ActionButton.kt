package com.mezri.radiofrance.core.designsystem.components.actionbutton

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mezri.radiofrance.core.designsystem.components.equalizer.Equalizer
import com.mezri.radiofrance.core.designsystem.components.loader.RadioLoader
import com.mezri.radiofrance.core.designsystem.theme.RFTheme
import com.mezri.radiofrance.core.designsystem.theme.StationColors
import org.jetbrains.compose.resources.painterResource
import radiofrancedemo.core.designsystem.generated.resources.Res
import radiofrancedemo.core.designsystem.generated.resources.ic_play

@Composable
fun ActionButton(
    state: ActionButtonState,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(CircleShape)
            .then(
                if (state.status == PlaybackStatus.Idle) Modifier.border(
                    color = RFTheme.colors.border,
                    width = 1.dp,
                    shape = CircleShape
                ) else Modifier
            )
            .clickable(enabled = state.status == PlaybackStatus.Idle) { onClick() },
        contentAlignment = Alignment.Center,
    ) {
        AnimatedContent(
            targetState = state.status,
            contentAlignment = Alignment.Center,
            transitionSpec = { fadeIn() togetherWith fadeOut() },
            label = "actionButtonContent",
        ) { status ->
            when (status) {
                PlaybackStatus.Playing ->
                    Equalizer(color = state.stationColor, modifier = Modifier.size(20.dp))

                PlaybackStatus.Loading ->
                    RadioLoader(
                        color = state.stationColor,
                        modifier = Modifier.size(24.dp),
                        strokeWidth = 3.dp
                    )

                PlaybackStatus.Idle ->
                    Icon(
                        painter = painterResource(Res.drawable.ic_play),
                        tint = RFTheme.colors.textPrimary,
                        contentDescription = null,
                        modifier = Modifier.size(32.dp)
                    )
            }
        }
    }
}

@Preview
@Composable
private fun PreviewActionButton() {
    RFTheme {
        ActionButton(
            state = ActionButtonState(status = PlaybackStatus.Idle, stationColor = StationColors.Mouv),
            onClick = {},
            modifier = Modifier.size(48.dp)
        )
    }
}

@Preview
@Composable
private fun PreviewActionButtonLoading() {
    RFTheme {
        ActionButton(
            state = ActionButtonState(status = PlaybackStatus.Loading, stationColor = StationColors.Mouv),
            onClick = {},
            modifier = Modifier.size(48.dp)
        )
    }
}

@Preview
@Composable
private fun PreviewActionButtonPlaying() {
    RFTheme {
        ActionButton(
            state = ActionButtonState(status = PlaybackStatus.Playing, stationColor = StationColors.Mouv),
            onClick = {},
            modifier = Modifier.size(48.dp)
        )
    }
}
