package com.mezri.radiofrance.feature.home.data

import com.mezri.radiofrance.core.domain.DomainResult
import com.mezri.radiofrance.feature.home.domain.Station
import com.mezri.radiofrance.feature.home.domain.StationsRepository

internal class StationsRepositoryImpl(
    private val remoteDataSource: StationsRemoteDataSource,
    private val stationsMapper: StationsMapper
) : StationsRepository {
    override suspend fun getStations(): DomainResult<List<Station>> {
        return when (val result = remoteDataSource.getStations()) {
            is DomainResult.Success -> DomainResult.Success(stationsMapper.mapStations(result.value))
            is DomainResult.Failure -> DomainResult.Failure(result.error)
        }
    }
}