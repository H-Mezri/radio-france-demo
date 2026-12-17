package com.mezri.radiofrance.feature.home.ui

internal sealed interface HomeIntent {
    data object Refresh : HomeIntent
    data class SelectStation(val stationId: String) : HomeIntent
}