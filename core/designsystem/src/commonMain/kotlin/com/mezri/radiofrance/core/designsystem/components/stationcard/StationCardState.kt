package com.mezri.radiofrance.core.designsystem.components.stationcard

import com.mezri.radiofrance.core.designsystem.components.actionbutton.ActionButtonState
import com.mezri.radiofrance.core.designsystem.components.stationlogo.StationLogoState

data class StationCardState(
    val id: String,
    val logoState: StationLogoState,
    val title: String,
    val isLive: Boolean,
    val actionButtonState: ActionButtonState
)
