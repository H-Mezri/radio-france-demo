package com.mezri.radiofrance.feature.player.ui

import androidx.compose.ui.graphics.Color
import com.mezri.radiofrance.core.designsystem.components.stationlogo.StationLogoState
import com.mezri.radiofrance.core.designsystem.theme.StationColors
import com.mezri.radiofrance.core.domain.StationBrand
import com.mezri.radiofrance.core.player.PlayableMedia
import com.mezri.radiofrance.core.player.PlayerState

internal class MiniPlayerStateMapper {
    fun map(playerState: PlayerState, isExpanded: Boolean): MiniPlayerState {
        return when (playerState) {
            PlayerState.Idle -> MiniPlayerState.Hidden
            is PlayerState.Buffering -> mapVisible(
                playerState.media,
                MiniPlayerState.Status.Loading,
                isExpanded
            )

            is PlayerState.Playing -> mapVisible(
                playerState.media,
                MiniPlayerState.Status.Playing,
                isExpanded
            )

            is PlayerState.Paused -> mapVisible(
                playerState.media,
                MiniPlayerState.Status.Paused,
                isExpanded
            )

            is PlayerState.Error -> mapVisible(
                playerState.media,
                MiniPlayerState.Status.Error,
                isExpanded
            )
        }
    }

    private fun mapVisible(media: PlayableMedia, status: MiniPlayerState.Status, isExpanded: Boolean): MiniPlayerState.Visible {
        return MiniPlayerState.Visible(
            stationLogoState = StationLogoState(
                getStationInitials(media.brand),
                getStationColor(media.brand)
            ),
            title = media.title,
            status = status,
            isExpanded = isExpanded,
        )
    }

    private fun getStationColor(brand: StationBrand): Color {
        return when (brand) {
            StationBrand.Fip -> StationColors.Fip
            StationBrand.FranceCulture -> StationColors.FranceCulture
            StationBrand.FranceInter -> StationColors.FranceInter
            StationBrand.FranceMusique -> StationColors.FranceMusique
            StationBrand.FranceInfo -> StationColors.FranceInfo
            StationBrand.Mouv -> StationColors.Mouv
            StationBrand.Unknown -> StationColors.Default
        }
    }

    private fun getStationInitials(brand: StationBrand): String {
        return when (brand) {
            StationBrand.Fip -> "FIP"
            StationBrand.FranceCulture -> "FC"
            StationBrand.FranceInter -> "FI"
            StationBrand.FranceMusique -> "FM"
            StationBrand.FranceInfo -> "FI"
            StationBrand.Mouv -> "M"
            StationBrand.Unknown -> "RF"
        }
    }
}