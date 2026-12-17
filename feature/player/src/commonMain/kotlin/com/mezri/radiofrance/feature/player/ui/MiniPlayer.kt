package com.mezri.radiofrance.feature.player.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mezri.radiofrance.core.designsystem.components.loader.RadioLoader
import com.mezri.radiofrance.core.designsystem.components.stationlogo.StationLogo
import com.mezri.radiofrance.core.designsystem.components.stationlogo.StationLogoState
import com.mezri.radiofrance.core.designsystem.theme.RFDimens
import com.mezri.radiofrance.core.designsystem.theme.RFTheme
import com.mezri.radiofrance.core.designsystem.theme.StationColors
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import radiofrancedemo.core.designsystem.generated.resources.ic_close
import radiofrancedemo.core.designsystem.generated.resources.ic_pause
import radiofrancedemo.core.designsystem.generated.resources.ic_play
import radiofrancedemo.core.designsystem.generated.resources.live
import radiofrancedemo.feature.player.generated.resources.Res
import radiofrancedemo.feature.player.generated.resources.player_close
import radiofrancedemo.feature.player.generated.resources.player_error
import radiofrancedemo.feature.player.generated.resources.player_loading
import radiofrancedemo.feature.player.generated.resources.player_pause
import radiofrancedemo.feature.player.generated.resources.player_paused
import radiofrancedemo.feature.player.generated.resources.player_play
import radiofrancedemo.feature.player.generated.resources.player_playing
import radiofrancedemo.core.designsystem.generated.resources.Res as DesignRes

@Composable
fun MiniPlayer(modifier: Modifier = Modifier) {
    val viewModel = koinViewModel<MiniPlayerViewModel>()
    val state by viewModel.state.collectAsStateWithLifecycle()
    MiniPlayer(state = state, onIntent = viewModel::onIntent, modifier = modifier)
}

@Composable
private fun MiniPlayer(
    state: MiniPlayerState,
    onIntent: (MiniPlayerIntent) -> Unit,
    modifier: Modifier = Modifier,
) {
    if (state !is MiniPlayerState.Visible) return

    Surface(
        modifier = modifier.fillMaxWidth().height(RFDimens.MiniPlayerHeight),
        color = RFTheme.colors.playerBackground,
        border = BorderStroke(1.dp, RFTheme.colors.border),
        shape = RoundedCornerShape(16.dp),
        tonalElevation = 3.dp,
        shadowElevation = 8.dp,
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StationLogo(state.stationLogoState)
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(statusLabel(state.status)),
                        style = MaterialTheme.typography.titleSmall,
                        color = if (state.status == MiniPlayerState.Status.Error) {
                            RFTheme.colors.live
                        } else {
                            RFTheme.colors.textSecondary
                        },
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = state.title,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                if (state.status != MiniPlayerState.Status.Error) {
                    PlayPauseButton(
                        status = state.status,
                        color = state.stationLogoState.color,
                        onClick = { onIntent(MiniPlayerIntent.TogglePlayPause) },
                    )
                }
                IconButton(onClick = { onIntent(MiniPlayerIntent.Close) }) {
                    Icon(
                        painter = painterResource(resource = DesignRes.drawable.ic_close),
                        contentDescription = stringResource(Res.string.player_close),
                        modifier = Modifier.size(28.dp),
                    )
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = stringResource(DesignRes.string.live),
                    style = MaterialTheme.typography.bodySmall,
                    color = RFTheme.colors.live,
                )
                Box(
                    modifier = Modifier.height(3.dp).weight(1f)
                        .background(state.stationLogoState.color)
                )
            }
        }
    }
}

@Composable
private fun PlayPauseButton(
    status: MiniPlayerState.Status,
    color: Color,
    onClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .size(48.dp)
            .clip(CircleShape)
            .background(color)
            .clickable(
                enabled = status != MiniPlayerState.Status.Loading,
                role = Role.Button,
                onClick = onClick,
            ),
        contentAlignment = Alignment.Center,
    ) {
        when (status) {
            MiniPlayerState.Status.Loading ->
                RadioLoader(
                    color = RFTheme.colors.textPrimary,
                    modifier = Modifier.size(24.dp),
                    strokeWidth = 3.dp
                )

            MiniPlayerState.Status.Playing ->
                Icon(
                    painter = painterResource(DesignRes.drawable.ic_pause),
                    contentDescription = stringResource(Res.string.player_pause),
                    tint = RFTheme.colors.textPrimary,
                )

            MiniPlayerState.Status.Paused ->
                Icon(
                    painter = painterResource(DesignRes.drawable.ic_play),
                    contentDescription = stringResource(Res.string.player_play),
                    tint = RFTheme.colors.textPrimary,
                )

            MiniPlayerState.Status.Error -> Unit
        }
    }
}

private fun statusLabel(status: MiniPlayerState.Status): StringResource = when (status) {
    MiniPlayerState.Status.Loading -> Res.string.player_loading
    MiniPlayerState.Status.Playing -> Res.string.player_playing
    MiniPlayerState.Status.Paused -> Res.string.player_paused
    MiniPlayerState.Status.Error -> Res.string.player_error
}

@Preview
@Composable
private fun MiniPlayerPreview() {
    RFTheme {
        MiniPlayer(
            state = MiniPlayerState.Visible(
                stationLogoState = StationLogoState("M", StationColors.Mouv),
                title = "Mouv'",
                status = MiniPlayerState.Status.Playing
            ),
            onIntent = {},
        )
    }
}