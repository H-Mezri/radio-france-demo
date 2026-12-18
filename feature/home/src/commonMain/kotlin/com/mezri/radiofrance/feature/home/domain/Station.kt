package com.mezri.radiofrance.feature.home.domain

import com.mezri.radiofrance.core.domain.StationBrand

internal data class Station(
    val id: String,
    val brand: StationBrand,
    val name: String,
    val streamUrl: String,
    val isLive: Boolean,
    val isWebRadio: Boolean,
)