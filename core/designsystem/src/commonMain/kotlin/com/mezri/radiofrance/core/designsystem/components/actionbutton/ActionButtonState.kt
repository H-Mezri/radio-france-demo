package com.mezri.radiofrance.core.designsystem.components.actionbutton

import androidx.compose.ui.graphics.Color

data class ActionButtonState(val status: PlaybackStatus, val stationColor: Color)
enum class PlaybackStatus { Idle, Loading, Playing }
