package com.mezri.radiofrance.feature.home.ui

import com.mezri.radiofrance.core.player.PlayableMedia
import com.mezri.radiofrance.feature.home.domain.Station

internal class PlayableMediaMapper {
    fun mapToPlayableMedia(station: Station): PlayableMedia {
        return PlayableMedia(station.id, station.name, station.streamUrl, station.brand)
    }
}