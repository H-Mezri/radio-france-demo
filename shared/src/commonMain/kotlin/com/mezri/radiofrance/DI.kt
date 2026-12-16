package com.mezri.radiofrance

import com.mezri.radiofrance.core.logging.di.loggingModule
import com.mezri.radiofrance.core.network.di.networkModule
import com.mezri.radiofrance.feature.home.di.homeModule
import com.mezri.radiofrance.navigation.navigationModule
import org.koin.core.context.startKoin

fun setupDI(isDebug: Boolean) {
    startKoin {
        modules(
            loggingModule(isDebug),
            networkModule,
            homeModule,
            navigationModule,
        )
    }
}