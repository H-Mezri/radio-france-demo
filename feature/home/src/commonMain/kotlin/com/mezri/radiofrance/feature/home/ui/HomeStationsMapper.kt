package com.mezri.radiofrance.feature.home.ui

import androidx.compose.ui.graphics.Color
import com.mezri.radiofrance.core.designsystem.components.actionbutton.ActionButtonState
import com.mezri.radiofrance.core.designsystem.components.actionbutton.PlaybackStatus
import com.mezri.radiofrance.core.designsystem.components.stationcard.StationCardState
import com.mezri.radiofrance.core.designsystem.components.stationlogo.StationLogoState
import com.mezri.radiofrance.core.designsystem.theme.StationColors
import com.mezri.radiofrance.core.player.PlayerState
import com.mezri.radiofrance.feature.home.domain.Station
import com.mezri.radiofrance.core.domain.StationBrand
import radiofrancedemo.feature.home.generated.resources.Res
import radiofrancedemo.feature.home.generated.resources.home_station_radio
import radiofrancedemo.feature.home.generated.resources.home_station_webradio

internal class HomeStationsMapper {
    fun map(stations: List<Station>, playerState: PlayerState): List<StationCardState> {
        return stations.map { station ->
            val stationColor = getStationColor(station.brand)
            StationCardState(
                id = station.id,
                logoState = StationLogoState(getStationInitials(station.brand), stationColor),
                title = station.name,
                subtitle = if (station.isWebRadio) {
                    Res.string.home_station_webradio
                } else {
                    Res.string.home_station_radio
                },
                actionButtonState = ActionButtonState(
                    status = getPlaybackStatus(station.id, playerState),
                    stationColor = stationColor
                )
            )
        }
    }

    fun mapHalo(stations: List<Station>, playerState: PlayerState): Color? {
        val stationId = when (playerState) {
            is PlayerState.Buffering -> playerState.media.id
            is PlayerState.Playing -> playerState.media.id
            is PlayerState.Paused -> playerState.media.id
            PlayerState.Idle, is PlayerState.Error -> return null
        }
        val station = stations.find { it.id == stationId } ?: return null
        return getStationColor(station.brand)
    }

    private fun getPlaybackStatus(stationId: String, playerState: PlayerState): PlaybackStatus =
        when (playerState) {
            is PlayerState.Buffering ->
                if (playerState.media.id == stationId) PlaybackStatus.Loading else PlaybackStatus.Idle

            is PlayerState.Playing ->
                if (playerState.media.id == stationId) PlaybackStatus.Playing else PlaybackStatus.Idle

            PlayerState.Idle, is PlayerState.Paused, is PlayerState.Error -> PlaybackStatus.Idle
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
