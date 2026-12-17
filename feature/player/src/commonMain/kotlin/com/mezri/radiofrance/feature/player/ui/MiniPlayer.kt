package com.mezri.radiofrance.feature.player.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import radiofrancedemo.core.designsystem.generated.resources.ic_close
import radiofrancedemo.core.designsystem.generated.resources.ic_pause
import radiofrancedemo.core.designsystem.generated.resources.ic_play
import radiofrancedemo.feature.player.generated.resources.Res
import radiofrancedemo.feature.player.generated.resources.player_close
import radiofrancedemo.feature.player.generated.resources.player_error
import radiofrancedemo.feature.player.generated.resources.player_pause
import radiofrancedemo.feature.player.generated.resources.player_play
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
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        tonalElevation = 3.dp,
        shadowElevation = 8.dp,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = state.title, maxLines = 1, overflow = TextOverflow.Ellipsis)
                if (state.status == MiniPlayerState.Status.Error) {
                    Text(
                        text = stringResource(Res.string.player_error),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error,
                    )
                }
            }
            when (state.status) {
                MiniPlayerState.Status.Loading ->
                    CircularProgressIndicator(modifier = Modifier.padding(12.dp).size(24.dp))

                MiniPlayerState.Status.Playing ->
                    IconButton(onClick = { onIntent(MiniPlayerIntent.TogglePlayPause) }) {
                        Icon(
                            painterResource(DesignRes.drawable.ic_pause),
                            stringResource(Res.string.player_pause)
                        )
                    }

                MiniPlayerState.Status.Paused ->
                    IconButton(onClick = { onIntent(MiniPlayerIntent.TogglePlayPause) }) {
                        Icon(
                            painterResource(DesignRes.drawable.ic_play),
                            stringResource(Res.string.player_play)
                        )
                    }

                MiniPlayerState.Status.Error -> Unit
            }
            IconButton(onClick = { onIntent(MiniPlayerIntent.Close) }) {
                Icon(
                    painterResource(DesignRes.drawable.ic_close),
                    stringResource(Res.string.player_close)
                )
            }
        }
    }
}

@Preview
@Composable
private fun MiniPlayerPreview() {
    MiniPlayer(
        state = MiniPlayerState.Visible("France Inter", MiniPlayerState.Status.Playing),
        onIntent = {},
    )
}