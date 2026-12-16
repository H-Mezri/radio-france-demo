package com.mezri.radiofrance.navigation

import com.mezri.radiofrance.feature.home.ui.HomeScreen
import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.dsl.module
import org.koin.dsl.navigation3.navigation

@OptIn(KoinExperimentalAPI::class)
internal val navigationModule = module {
    navigation<HomeKey> { HomeScreen() }
}