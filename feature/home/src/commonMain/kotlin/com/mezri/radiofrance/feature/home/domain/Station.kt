package com.mezri.radiofrance.feature.home.domain

internal data class Station(
    val id: String,
    val brand: StationBrand,
    val name: String,
    val streamUrl: String,
    val isLive: Boolean
)