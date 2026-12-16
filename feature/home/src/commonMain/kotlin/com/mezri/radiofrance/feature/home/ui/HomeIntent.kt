package com.mezri.radiofrance.feature.home.ui

import com.mezri.radiofrance.feature.home.domain.Station

internal sealed interface HomeIntent {
    data object Refresh : HomeIntent
    data class SelectStation(val station: Station) : HomeIntent
}