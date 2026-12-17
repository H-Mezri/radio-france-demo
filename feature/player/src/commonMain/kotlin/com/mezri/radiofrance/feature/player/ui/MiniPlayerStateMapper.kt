package com.mezri.radiofrance.feature.player.ui

import com.mezri.radiofrance.core.player.PlayerState

internal class MiniPlayerStateMapper {
    fun map(playerState: PlayerState): MiniPlayerState {
        return when (playerState) {
            PlayerState.Idle -> MiniPlayerState.Hidden
            is PlayerState.Buffering -> MiniPlayerState.Visible(
                playerState.media.title,
                MiniPlayerState.Status.Loading
            )

            is PlayerState.Playing -> MiniPlayerState.Visible(
                playerState.media.title,
                MiniPlayerState.Status.Playing
            )

            is PlayerState.Paused -> MiniPlayerState.Visible(
                playerState.media.title,
                MiniPlayerState.Status.Paused
            )

            is PlayerState.Error -> MiniPlayerState.Visible(
                playerState.media.title,
                MiniPlayerState.Status.Error
            )
        }
    }
}