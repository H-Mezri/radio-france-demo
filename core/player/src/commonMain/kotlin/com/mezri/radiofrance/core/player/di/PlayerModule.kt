package com.mezri.radiofrance.core.player.di

import org.koin.core.module.Module
import org.koin.dsl.module

val playerModule: Module = module {
    includes(playerPlatformModule())
}

internal expect fun playerPlatformModule(): Module