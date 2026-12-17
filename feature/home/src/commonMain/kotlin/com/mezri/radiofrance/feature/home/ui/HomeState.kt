package com.mezri.radiofrance.feature.home.ui

import com.mezri.radiofrance.core.domain.DomainError

internal data class HomeState(
    val stations: List<StationUi> = emptyList(),
    val isLoading: Boolean = false,
    val error: DomainError? = null,
)