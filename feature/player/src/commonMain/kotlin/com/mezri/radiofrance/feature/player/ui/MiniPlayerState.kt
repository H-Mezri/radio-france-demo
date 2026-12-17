package com.mezri.radiofrance.feature.player.ui

internal sealed interface MiniPlayerState {
    data object Hidden : MiniPlayerState
    data class Visible(val title: String, val status: Status) : MiniPlayerState

    enum class Status { Loading, Playing, Paused, Error }
}