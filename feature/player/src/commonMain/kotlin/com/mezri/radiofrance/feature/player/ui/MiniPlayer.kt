package com.mezri.radiofrance.feature.player.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.wrapContentHeight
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
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigationevent.NavigationEventInfo
import androidx.navigationevent.compose.NavigationBackHandler
import androidx.navigationevent.compose.rememberNavigationEventState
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
import radiofrancedemo.core.designsystem.generated.resources.ic_chevron_down
import radiofrancedemo.core.designsystem.generated.resources.ic_chevron_up
import radiofrancedemo.core.designsystem.generated.resources.ic_close
import radiofrancedemo.core.designsystem.generated.resources.ic_pause
import radiofrancedemo.core.designsystem.generated.resources.ic_play
import radiofrancedemo.core.designsystem.generated.resources.live
import radiofrancedemo.feature.player.generated.resources.Res
import radiofrancedemo.feature.player.generated.resources.player_close
import radiofrancedemo.feature.player.generated.resources.player_collapse
import radiofrancedemo.feature.player.generated.resources.player_error
import radiofrancedemo.feature.player.generated.resources.player_expand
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

    SharedTransitionLayout(modifier = modifier) {
        AnimatedContent(targetState = state.isExpanded, label = "playerExpansion") { isExpanded ->
            if (isExpanded) {
                ExpandedPlayer(
                    state = state,
                    onIntent = onIntent,
                    sharedTransitionScope = this@SharedTransitionLayout,
                    animatedVisibilityScope = this@AnimatedContent,
                )
            } else {
                CollapsedPlayer(
                    state = state,
                    onIntent = onIntent,
                    sharedTransitionScope = this@SharedTransitionLayout,
                    animatedVisibilityScope = this@AnimatedContent,
                )
            }
        }
    }
}

@Composable
private fun CollapsedPlayer(
    modifier: Modifier = Modifier,
    state: MiniPlayerState.Visible,
    onIntent: (MiniPlayerIntent) -> Unit,
    sharedTransitionScope: SharedTransitionScope,
    animatedVisibilityScope: AnimatedVisibilityScope,
) = with(sharedTransitionScope) {
    val statusText = stringResource(statusLabel(state.status))
    Box(
        modifier = Modifier
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .padding(RFDimens.MiniPlayerMargin)
    ) {
        Surface(
            modifier = modifier
                .fillMaxWidth()
                .height(RFDimens.MiniPlayerHeight)
                .sharedBounds(
                    sharedContentState = rememberSharedContentState(key = SharedKeys.CONTAINER),
                    animatedVisibilityScope = animatedVisibilityScope,
                )
                .semantics {
                    contentDescription = state.title
                    stateDescription = statusText
                    heading()
                    liveRegion = LiveRegionMode.Polite
                },
            color = RFTheme.colors.playerBackground,
            border = BorderStroke(1.dp, RFTheme.colors.border),
            shape = RoundedCornerShape(16.dp),
            tonalElevation = 3.dp,
            shadowElevation = 8.dp,
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clearAndSetSemantics {}
                    .clickable { onIntent(MiniPlayerIntent.Expand) }
            )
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
                    StationLogo(
                        state = state.stationLogoState,
                        modifier = Modifier.size(48.dp).sharedElement(
                            sharedContentState = rememberSharedContentState(key = SharedKeys.LOGO),
                            animatedVisibilityScope = animatedVisibilityScope,
                        )
                    )
                    Column(modifier = Modifier.weight(1f).clearAndSetSemantics {}) {
                        Text(
                            text = state.title,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.sharedBounds(
                                sharedContentState = rememberSharedContentState(key = SharedKeys.TITLE),
                                animatedVisibilityScope = animatedVisibilityScope,
                            ),
                        )
                        Text(
                            text = statusText,
                            style = MaterialTheme.typography.titleSmall,
                            color = if (state.status == MiniPlayerState.Status.Error) {
                                RFTheme.colors.live
                            } else {
                                RFTheme.colors.textSecondary
                            },
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.sharedBounds(
                                sharedContentState = rememberSharedContentState(key = SharedKeys.STATUS),
                                animatedVisibilityScope = animatedVisibilityScope,
                            ),
                        )
                    }
                    IconButton(
                        onClick = { onIntent(MiniPlayerIntent.Expand) },
                        modifier = Modifier.sharedBounds(
                            sharedContentState = rememberSharedContentState(key = SharedKeys.CHEVRON),
                            animatedVisibilityScope = animatedVisibilityScope,
                        ).clearAndSetSemantics {},
                    ) {
                        Icon(
                            painter = painterResource(resource = DesignRes.drawable.ic_chevron_up),
                            contentDescription = stringResource(Res.string.player_expand),
                            modifier = Modifier.size(32.dp),
                        )
                    }
                    if (state.status != MiniPlayerState.Status.Error) {
                        PlayPauseButton(
                            status = state.status,
                            color = state.stationLogoState.color,
                            onClick = { onIntent(MiniPlayerIntent.TogglePlayPause) },
                            modifier = Modifier.sharedElement(
                                sharedContentState = rememberSharedContentState(key = SharedKeys.PLAY_PAUSE),
                                animatedVisibilityScope = animatedVisibilityScope,
                            ),
                        )
                    }
                    IconButton(
                        onClick = { onIntent(MiniPlayerIntent.Close) },
                        modifier = Modifier.sharedElement(
                            sharedContentState = rememberSharedContentState(key = SharedKeys.CLOSE),
                            animatedVisibilityScope = animatedVisibilityScope,
                        ),
                    ) {
                        Icon(
                            painter = painterResource(resource = DesignRes.drawable.ic_close),
                            contentDescription = stringResource(Res.string.player_close),
                            modifier = Modifier.size(28.dp),
                        )
                    }
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .sharedElement(
                            sharedContentState = rememberSharedContentState(key = SharedKeys.LIVE),
                            animatedVisibilityScope = animatedVisibilityScope,
                        ).clearAndSetSemantics {},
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
}

@Composable
private fun ExpandedPlayer(
    modifier: Modifier = Modifier,
    state: MiniPlayerState.Visible,
    onIntent: (MiniPlayerIntent) -> Unit,
    sharedTransitionScope: SharedTransitionScope,
    animatedVisibilityScope: AnimatedVisibilityScope,
) = with(sharedTransitionScope) {
    Box(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(RFTheme.colors.playerScrim)
                .clearAndSetSemantics {}
                .clickable(
                    interactionSource = null,
                    indication = null
                ) { onIntent(MiniPlayerIntent.Collapse) }
        )
        Surface(
            modifier = modifier
                .align(Alignment.BottomCenter)
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(RFDimens.MiniPlayerMargin)
                .wrapContentHeight()
                .sharedBounds(
                    sharedContentState = rememberSharedContentState(key = SharedKeys.CONTAINER),
                    animatedVisibilityScope = animatedVisibilityScope,
                ),
            color = RFTheme.colors.playerBackground,
            border = BorderStroke(1.dp, RFTheme.colors.border),
            shape = RoundedCornerShape(16.dp),
            tonalElevation = 3.dp,
            shadowElevation = 8.dp,
        ) {
            Column(
                modifier = Modifier.wrapContentHeight().fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 24.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterVertically),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                StationLogo(
                    state.stationLogoState,
                    Modifier.fillMaxWidth().aspectRatio(1f).sharedElement(
                        sharedContentState = rememberSharedContentState(key = SharedKeys.LOGO),
                        animatedVisibilityScope = animatedVisibilityScope,
                    )
                )
                Column(
                    modifier = Modifier.fillMaxWidth().wrapContentHeight(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = state.title,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier
                            .sharedBounds(
                                sharedContentState = rememberSharedContentState(key = SharedKeys.TITLE),
                                animatedVisibilityScope = animatedVisibilityScope,
                            )
                            .semantics { heading() },
                    )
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
                        modifier = Modifier.sharedBounds(
                            sharedContentState = rememberSharedContentState(key = SharedKeys.STATUS),
                            animatedVisibilityScope = animatedVisibilityScope,
                        ).semantics {
                            liveRegion = LiveRegionMode.Polite
                        },
                    )
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .sharedElement(
                            sharedContentState = rememberSharedContentState(key = SharedKeys.LIVE),
                            animatedVisibilityScope = animatedVisibilityScope,
                        ).clearAndSetSemantics {},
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
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(
                        24.dp,
                        Alignment.CenterHorizontally
                    )
                ) {
                    IconButton(
                        onClick = { onIntent(MiniPlayerIntent.Collapse) },
                        modifier = Modifier.sharedBounds(
                            sharedContentState = rememberSharedContentState(key = SharedKeys.CHEVRON),
                            animatedVisibilityScope = animatedVisibilityScope,
                        ),
                    ) {
                        Icon(
                            painter = painterResource(resource = DesignRes.drawable.ic_chevron_down),
                            contentDescription = stringResource(Res.string.player_collapse),
                            modifier = Modifier.size(32.dp),
                        )
                    }
                    if (state.status != MiniPlayerState.Status.Error) {
                        PlayPauseButton(
                            status = state.status,
                            color = state.stationLogoState.color,
                            onClick = { onIntent(MiniPlayerIntent.TogglePlayPause) },
                            modifier = Modifier.sharedElement(
                                sharedContentState = rememberSharedContentState(key = SharedKeys.PLAY_PAUSE),
                                animatedVisibilityScope = animatedVisibilityScope,
                            ),
                        )
                    }
                    IconButton(
                        onClick = { onIntent(MiniPlayerIntent.Close) },
                        modifier = Modifier.sharedElement(
                            sharedContentState = rememberSharedContentState(key = SharedKeys.CLOSE),
                            animatedVisibilityScope = animatedVisibilityScope,
                        ),
                    ) {
                        Icon(
                            painter = painterResource(resource = DesignRes.drawable.ic_close),
                            contentDescription = stringResource(Res.string.player_close),
                            modifier = Modifier.size(28.dp),
                        )
                    }
                }
            }
        }
    }

    val navigationState = rememberNavigationEventState(currentInfo = NavigationEventInfo.None)
    NavigationBackHandler(
        state = navigationState,
        onBackCompleted = { onIntent(MiniPlayerIntent.Collapse) }
    )
}

@Composable
private fun PlayPauseButton(
    status: MiniPlayerState.Status,
    color: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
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

private object SharedKeys {
    const val CONTAINER = "player_container"
    const val LOGO = "player_logo"
    const val TITLE = "player_title"
    const val STATUS = "player_status"
    const val LIVE = "player_live"
    const val PLAY_PAUSE = "player_play_pause"
    const val CHEVRON = "player_chevron"
    const val CLOSE = "player_close"
}

@Preview
@Composable
private fun MiniCollapsedPlayerPreview() {
    RFTheme {
        MiniPlayer(
            state = MiniPlayerState.Visible(
                stationLogoState = StationLogoState("M", StationColors.Mouv),
                title = "Mouv'",
                status = MiniPlayerState.Status.Playing,
                isExpanded = false,
            ),
            onIntent = {},
        )
    }
}

@Preview
@Composable
private fun MiniExpandedPlayerPreview() {
    RFTheme {
        MiniPlayer(
            state = MiniPlayerState.Visible(
                stationLogoState = StationLogoState("M", StationColors.Mouv),
                title = "Mouv'",
                status = MiniPlayerState.Status.Playing,
                isExpanded = true,
            ),
            onIntent = {},
        )
    }
}