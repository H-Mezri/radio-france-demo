package com.mezri.radiofrance.feature.home.domain

import com.mezri.radiofrance.core.domain.DomainError
import com.mezri.radiofrance.core.domain.DomainResult
import com.mezri.radiofrance.core.domain.StationBrand
import dev.mokkery.answering.returns
import dev.mokkery.everySuspend
import dev.mokkery.mock
import dev.mokkery.verifySuspend
import kotlinx.coroutines.test.runTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class GetStationsUseCaseTest {

    private lateinit var getStationsUseCase: GetStationsUseCase
    private val repository = mock<StationsRepository>()

    private val station1 = Station(
        id = "123",
        brand = StationBrand.Mouv,
        name = "Mouv'",
        streamUrl = "www.mouv.com",
        isLive = true,
        isWebRadio = false,
    )
    private val station2 = Station(
        id = "124",
        brand = StationBrand.FranceInfo,
        name = "France info",
        streamUrl = "www.fi.com",
        isLive = true,
        isWebRadio = false,
    )

    @BeforeTest
    fun before() {
        getStationsUseCase = GetStationsUseCase(repository)
    }

    @Test
    fun returns_stations_sorted_by_name_when_repository_succeeds() = runTest {
        // GIVEN
        everySuspend { repository.getStations() } returns DomainResult.Success(
            listOf(station1, station2)
        )

        // WHEN
        val result = getStationsUseCase()

        // THEN
        verifySuspend { repository.getStations() }
        assertTrue(result is DomainResult.Success)
        assertEquals(listOf(station2, station1), result.value)
    }

    @Test
    fun returns_failure_when_repository_fails() = runTest {
        // GIVEN
        everySuspend { repository.getStations() } returns DomainResult.Failure(DomainError.Unknown)

        // WHEN
        val result = getStationsUseCase()

        // THEN
        verifySuspend { repository.getStations() }
        assertTrue(result is DomainResult.Failure)
        assertEquals(DomainError.Unknown, result.error)
    }

    @Test
    fun returns_empty_list_when_repository_returns_no_station() = runTest {
        // GIVEN
        everySuspend { repository.getStations() } returns DomainResult.Success(emptyList())

        // WHEN
        val result = getStationsUseCase()

        // THEN
        verifySuspend { repository.getStations() }
        assertTrue(result is DomainResult.Success)
        assertTrue(result.value.isEmpty())
    }
}
