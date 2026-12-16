package com.mezri.radiofrance.feature.home.ui

import com.mezri.radiofrance.core.domain.DomainError
import com.mezri.radiofrance.feature.home.domain.Station

internal data class HomeState(
    val stations: List<Station> = emptyList(),
    val isLoading: Boolean = false,
    val error: DomainError? = null,
)