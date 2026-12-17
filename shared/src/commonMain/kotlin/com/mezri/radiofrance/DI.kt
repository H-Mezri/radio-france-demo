package com.mezri.radiofrance

import com.mezri.radiofrance.core.logging.di.loggingModule
import com.mezri.radiofrance.core.network.di.networkModule
import com.mezri.radiofrance.core.player.di.playerModule
import com.mezri.radiofrance.feature.home.di.homeModule
import com.mezri.radiofrance.feature.player.di.playerFeatureModule
import com.mezri.radiofrance.navigation.navigationModule
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

fun setupDI(isDebug: Boolean, platformConfig: KoinAppDeclaration = {}) {
    startKoin {
        platformConfig()
        modules(appModules(isDebug))
    }
}

internal fun appModules(isDebug: Boolean) = listOf(
    loggingModule(isDebug),
    networkModule,
    playerModule,
    playerFeatureModule,
    homeModule,
    navigationModule,
)