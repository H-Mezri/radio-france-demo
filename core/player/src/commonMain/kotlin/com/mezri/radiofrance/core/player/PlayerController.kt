package com.mezri.radiofrance.core.player

import kotlinx.coroutines.flow.StateFlow

interface PlayerController {
    val state: StateFlow<PlayerState>
    fun play(media: PlayableMedia)
    fun pause()
    fun resume()
    fun stop()
}