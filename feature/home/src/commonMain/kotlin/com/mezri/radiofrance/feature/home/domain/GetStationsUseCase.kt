package com.mezri.radiofrance.feature.home.domain

import com.mezri.radiofrance.core.domain.DomainResult

internal class GetStationsUseCase(private val repository: StationsRepository) {
    suspend operator fun invoke(): DomainResult<List<Station>> {
        return when (val result = repository.getStations()) {
            is DomainResult.Success -> DomainResult.Success(sortStations(result.value))
            is DomainResult.Failure -> result
        }
    }

    private fun sortStations(stations: List<Station>): List<Station> {
        return stations.sortedWith(
            compareBy(
                { it.isWebRadio },
                { it.name.lowercase() }
            )
        )
    }
}