package com.mezri.radiofrance.feature.home.data

import com.mezri.radiofrance.feature.home.domain.Station
import com.mezri.radiofrance.feature.home.graphql.GetStationsQuery

internal class StationsMapper {
    internal fun mapStations(data: GetStationsQuery.Data): List<Station> {
        return data.brands.orEmpty().mapNotNull { brand ->
            if (brand?.liveStream.isNullOrBlank()) return@mapNotNull null
            Station(id = brand.id, name = brand.title, streamUrl = brand.liveStream)
        }
    }
}