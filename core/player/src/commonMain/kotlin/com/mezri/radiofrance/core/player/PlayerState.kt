package com.mezri.radiofrance.core.player

sealed interface PlayerState {
    data object Idle : PlayerState
    data class Buffering(val media: PlayableMedia) : PlayerState
    data class Playing(val media: PlayableMedia) : PlayerState
    data class Paused(val media: PlayableMedia) : PlayerState
    data class Error(val media: PlayableMedia) : PlayerState
}