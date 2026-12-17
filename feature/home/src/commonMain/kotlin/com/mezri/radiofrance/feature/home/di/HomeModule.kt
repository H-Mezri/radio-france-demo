package com.mezri.radiofrance.feature.home.di

import com.mezri.radiofrance.feature.home.data.StationsMapper
import com.mezri.radiofrance.feature.home.data.StationsRemoteDataSource
import com.mezri.radiofrance.feature.home.data.StationsRepositoryImpl
import com.mezri.radiofrance.feature.home.domain.GetStationsUseCase
import com.mezri.radiofrance.feature.home.domain.StationsRepository
import com.mezri.radiofrance.feature.home.ui.HomeStationsMapper
import com.mezri.radiofrance.feature.home.ui.HomeViewModel
import com.mezri.radiofrance.feature.home.ui.PlayableMediaMapper
import org.koin.core.module.Module
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val homeModule: Module = module {
    factoryOf(::StationsRemoteDataSource)
    factoryOf(::StationsRepositoryImpl) bind StationsRepository::class
    factoryOf(::StationsMapper)

    factoryOf(::GetStationsUseCase)

    viewModelOf(::HomeViewModel)
    factoryOf(::PlayableMediaMapper)
    factoryOf(::HomeStationsMapper)
}