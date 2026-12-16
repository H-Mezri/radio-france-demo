package com.mezri.radiofrance.core.network.di

import com.mezri.radiofrance.core.network.createApolloClient
import org.koin.core.module.Module
import org.koin.dsl.module

val networkModule: Module = module {
    single { createApolloClient(logger = get()) }
}