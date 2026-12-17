package com.mezri.radiofrance.core.player.di

import com.mezri.radiofrance.core.player.AvPlayerController
import com.mezri.radiofrance.core.player.PlayerController
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

internal actual fun playerPlatformModule(): Module = module {
    singleOf(::AvPlayerController) bind PlayerController::class
}