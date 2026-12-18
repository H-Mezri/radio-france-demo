package com.mezri.radiofrance.core.designsystem.components.stationcard

import com.mezri.radiofrance.core.designsystem.components.actionbutton.ActionButtonState
import com.mezri.radiofrance.core.designsystem.components.stationlogo.StationLogoState
import org.jetbrains.compose.resources.StringResource

data class StationCardState(
    val id: String,
    val logoState: StationLogoState,
    val title: String,
    val subtitle: StringResource,
    val actionButtonState: ActionButtonState
)
