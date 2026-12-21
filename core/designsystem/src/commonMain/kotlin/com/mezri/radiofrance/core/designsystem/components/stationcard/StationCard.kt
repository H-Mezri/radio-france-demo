package com.mezri.radiofrance.core.designsystem.components.stationcard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.disabled
import androidx.compose.ui.semantics.onClick
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mezri.radiofrance.core.designsystem.components.actionbutton.ActionButton
import com.mezri.radiofrance.core.designsystem.components.actionbutton.ActionButtonState
import com.mezri.radiofrance.core.designsystem.components.actionbutton.PlaybackStatus
import com.mezri.radiofrance.core.designsystem.components.stationlogo.StationLogo
import com.mezri.radiofrance.core.designsystem.components.stationlogo.StationLogoState
import com.mezri.radiofrance.core.designsystem.theme.RFTheme
import com.mezri.radiofrance.core.designsystem.theme.StationColors
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import radiofrancedemo.core.designsystem.generated.resources.Res
import radiofrancedemo.core.designsystem.generated.resources.live
import radiofrancedemo.core.designsystem.generated.resources.station_card_loading
import radiofrancedemo.core.designsystem.generated.resources.station_card_play
import radiofrancedemo.core.designsystem.generated.resources.station_card_playing

@Composable
fun StationCard(
    stationCardState: StationCardState,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Accessibilité
    val status = stationCardState.actionButtonState.status
    val playLabel = stringResource(Res.string.station_card_play)
    val stateLabel = when (status) {
        PlaybackStatus.Playing -> stringResource(Res.string.station_card_playing)
        PlaybackStatus.Loading -> stringResource(Res.string.station_card_loading)
        PlaybackStatus.Idle -> null
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(72.dp)
            .semantics(mergeDescendants = true) {
                role = Role.Button
                stateLabel?.let { stateDescription = it }
                if (status == PlaybackStatus.Idle) {
                    onClick(label = playLabel, action = { onClick(); true })
                } else {
                    disabled()
                }
            },
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        StationLogo(stationCardState.logoState, Modifier.size(48.dp))
        StationInfo(stationCardState.title, stationCardState.subtitle, Modifier.weight(1f))
        ActionButton(
            state = stationCardState.actionButtonState,
            onClick = onClick,
            modifier = Modifier.size(48.dp).clearAndSetSemantics {}
        )
    }
}

@Composable
private fun StationInfo(
    title: String,
    subtitle: StringResource,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxHeight(),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = title,
            color = RFTheme.colors.textPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = stringResource(subtitle),
            color = RFTheme.colors.textSecondary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Preview
@Composable
private fun PreviewStationCard() {
    RFTheme {
        StationCard(
            StationCardState(
                id = "123",
                logoState = StationLogoState("Mouv'", StationColors.Mouv),
                title = "Mouv'",
                subtitle = Res.string.live,
                actionButtonState = ActionButtonState(status = PlaybackStatus.Playing, stationColor = StationColors.Mouv)
            ),
            onClick = {}
        )
    }
}