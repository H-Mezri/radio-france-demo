package com.mezri.radiofrance.feature.player.di

import com.mezri.radiofrance.feature.player.ui.MiniPlayerStateMapper
import com.mezri.radiofrance.feature.player.ui.MiniPlayerViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val playerFeatureModule: Module = module {
    viewModelOf(::MiniPlayerViewModel)
    factoryOf(::MiniPlayerStateMapper)
}