package com.mezri.radiofrance.feature.home.ui

import com.mezri.radiofrance.feature.home.domain.Station

internal class HomeStateMapper {
    fun map(stations: List<Station>): List<StationUi> {
        return stations.map { station -> StationUi(id = station.id, name = station.name) }
    }
}