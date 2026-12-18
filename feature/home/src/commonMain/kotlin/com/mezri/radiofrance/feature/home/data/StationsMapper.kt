package com.mezri.radiofrance.feature.home.data

import com.mezri.radiofrance.feature.home.domain.Station
import com.mezri.radiofrance.core.domain.StationBrand
import com.mezri.radiofrance.feature.home.graphql.GetStationsQuery

internal class StationsMapper {
    fun mapStations(data: GetStationsQuery.Data): List<Station> {
        return data.brands.orEmpty().filterNotNull().flatMap { brand ->
            val stationBrand = mapBrand(brand.id)
            val station = brand.liveStream
                ?.takeIf { it.isNotBlank() }
                ?.let { stream ->
                    Station(
                        id = brand.id,
                        brand = stationBrand,
                        name = brand.title,
                        streamUrl = stream,
                        isLive = true,
                        isWebRadio = false,
                    )
                }
            val webRadios = brand.webRadios.orEmpty().filterNotNull().mapNotNull { webRadio ->
                webRadio.liveStream
                    ?.takeIf { it.isNotBlank() }
                    ?.let { stream ->
                        Station(
                            id = webRadio.id,
                            brand = stationBrand,
                            name = webRadio.title,
                            streamUrl = stream,
                            isLive = true,
                            isWebRadio = true,
                        )
                    }
            }
            listOfNotNull(station) + webRadios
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
