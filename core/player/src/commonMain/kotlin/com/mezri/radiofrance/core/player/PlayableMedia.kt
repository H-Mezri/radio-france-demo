package com.mezri.radiofrance.core.player

import com.mezri.radiofrance.core.domain.StationBrand

data class PlayableMedia(
    val id: String,
    val title: String,
    val streamUrl: String,
    val brand: StationBrand
)