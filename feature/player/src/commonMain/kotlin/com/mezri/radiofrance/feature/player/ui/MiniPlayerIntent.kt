package com.mezri.radiofrance.feature.player.ui

internal sealed interface MiniPlayerIntent {
    data object TogglePlayPause : MiniPlayerIntent
    data object Close : MiniPlayerIntent
}