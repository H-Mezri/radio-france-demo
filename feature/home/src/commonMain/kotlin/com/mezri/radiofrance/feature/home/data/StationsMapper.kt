package com.mezri.radiofrance.feature.home.data

import com.mezri.radiofrance.feature.home.domain.Station
import com.mezri.radiofrance.feature.home.domain.StationBrand
import com.mezri.radiofrance.feature.home.graphql.GetStationsQuery

internal class StationsMapper {
    fun mapStations(data: GetStationsQuery.Data): List<Station> {
        return data.brands.orEmpty().mapNotNull { brand ->
            if (brand?.liveStream.isNullOrBlank()) return@mapNotNull null
            Station(
                id = brand.id,
                brand = mapBrand(brand.id),
                name = brand.title,
                streamUrl = brand.liveStream,
                isLive = true
            )
        }
    }

    private fun mapBrand(id: String): StationBrand = when (id) {
        "FRANCEINTER" -> StationBrand.FranceInter
        "FRANCEINFO" -> StationBrand.FranceInfo
        "FRANCEMUSIQUE" -> StationBrand.FranceMusique
        "FRANCECULTURE" -> StationBrand.FranceCulture
        "MOUV" -> StationBrand.Mouv
        "FIP" -> StationBrand.Fip
        else -> StationBrand.Unknown
    }
}
