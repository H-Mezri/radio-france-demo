package com.mezri.radiofrance.feature.home.domain

import com.mezri.radiofrance.core.domain.DomainResult

internal interface StationsRepository {
    suspend fun getStations(): DomainResult<List<Station>>
}