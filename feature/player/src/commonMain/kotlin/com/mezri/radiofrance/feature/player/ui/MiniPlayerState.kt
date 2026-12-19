package com.mezri.radiofrance.feature.player.ui

import com.mezri.radiofrance.core.designsystem.components.stationlogo.StationLogoState

internal sealed interface MiniPlayerState {
    data object Hidden : MiniPlayerState
    data class Visible(
        val stationLogoState: StationLogoState,
        val title: String,
        val status: Status,
        val isExpanded: Boolean,
    ) : MiniPlayerState

    enum class Status { Loading, Playing, Paused, Error }
}