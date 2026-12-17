package com.mezri.radiofrance.feature.home.ui

import androidx.compose.ui.graphics.Color
import com.mezri.radiofrance.core.designsystem.components.stationcard.StationCardState
import com.mezri.radiofrance.core.domain.DomainError

internal data class HomeUiState(
    val stations: List<StationCardState> = emptyList(),
    val isLoading: Boolean = false,
    val error: DomainError? = null,
    val haloColor: Color? = null
)