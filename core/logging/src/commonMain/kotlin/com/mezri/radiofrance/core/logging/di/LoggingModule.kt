package com.mezri.radiofrance.core.logging.di

import com.mezri.radiofrance.core.logging.Logger
import com.mezri.radiofrance.core.logging.NoOpLogger
import com.mezri.radiofrance.core.logging.PrintlnLogger
import org.koin.core.module.Module
import org.koin.dsl.module

fun loggingModule(isDebug: Boolean): Module = module {
    single<Logger> { if (isDebug) PrintlnLogger() else NoOpLogger() }
}