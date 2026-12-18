package com.mezri.radiofrance.feature.home.ui

import com.mezri.radiofrance.core.designsystem.components.actionbutton.ActionButtonState
import com.mezri.radiofrance.core.designsystem.components.actionbutton.PlaybackStatus
import com.mezri.radiofrance.core.designsystem.components.stationcard.StationCardState
import com.mezri.radiofrance.core.designsystem.components.stationlogo.StationLogoState
import com.mezri.radiofrance.core.designsystem.theme.StationColors
import com.mezri.radiofrance.core.domain.DomainError
import com.mezri.radiofrance.core.domain.DomainResult
import com.mezri.radiofrance.core.domain.StationBrand
import com.mezri.radiofrance.core.player.PlayableMedia
import com.mezri.radiofrance.core.player.PlayerController
import com.mezri.radiofrance.core.player.PlayerState
import com.mezri.radiofrance.feature.home.domain.GetStationsUseCase
import com.mezri.radiofrance.feature.home.domain.Station
import com.mezri.radiofrance.feature.home.domain.StationsRepository
import dev.mokkery.answering.calls
import dev.mokkery.answering.returns
import dev.mokkery.every
import dev.mokkery.everySuspend
import dev.mokkery.matcher.any
import dev.mokkery.mock
import dev.mokkery.verify
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue
import kotlin.time.Duration.Companion.milliseconds
import radiofrancedemo.feature.home.generated.resources.Res
import radiofrancedemo.feature.home.generated.resources.home_station_radio

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    private lateinit var homeViewModel: HomeViewModel

    private val repository: StationsRepository = mock()
    private val getStationsUseCase: GetStationsUseCase = GetStationsUseCase(repository)
    private val playerController: PlayerController = mock()
    private val homeStationsMapper: HomeStationsMapper = HomeStationsMapper()
    private val playableMediaMapper: PlayableMediaMapper = PlayableMediaMapper()
    private val playerState = MutableStateFlow<PlayerState>(PlayerState.Idle)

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
    private val mapperStation1 = StationCardState(
        id = "124",
        logoState = StationLogoState(title = "FI", color = StationColors.FranceInfo),
        title = "France info",
        subtitle = Res.string.home_station_radio,
        actionButtonState = ActionButtonState(
            status = PlaybackStatus.Idle,
            stationColor = StationColors.FranceInfo
        )
    )
    private val mapperStation2 = StationCardState(
        id = "123",
        logoState = StationLogoState(title = "M", color = StationColors.Mouv),
        title = "Mouv'",
        subtitle = Res.string.home_station_radio,
        actionButtonState = ActionButtonState(
            status = PlaybackStatus.Idle,
            stationColor = StationColors.Mouv
        )
    )

    @BeforeTest
    fun before() {
        Dispatchers.setMain(StandardTestDispatcher())
    }

    @Test
    fun on_init_loads_stations() = runTest {
        // GIVEN
        val expectedStations = listOf(mapperStation1, mapperStation2)
        every { playerController.state } returns playerState
        everySuspend { repository.getStations() } calls {
            delay(200.milliseconds)
            DomainResult.Success(listOf(station1, station2))
        }

        // WHEN
        createViewModel()
        runCurrent()

        // THEN
        assertTrue(homeViewModel.state.value.isLoading)
        advanceUntilIdle()
        val state = homeViewModel.state.value
        assertFalse(state.isLoading)
        assertEquals(expectedStations, state.stations)
    }

    @Test
    fun on_init_failure_shows_error() = runTest {
        // GIVEN
        every { playerController.state } returns playerState
        everySuspend { repository.getStations() } calls {
            delay(200.milliseconds)
            DomainResult.Failure(DomainError.Unknown)
        }

        // WHEN
        createViewModel()
        runCurrent()

        // THEN
        assertTrue(homeViewModel.state.value.isLoading)
        advanceUntilIdle()
        val state = homeViewModel.state.value
        assertFalse(state.isLoading)
        assertEquals(DomainError.Unknown, state.error)
        assertTrue(state.stations.isEmpty())
    }

    @Test
    fun on_intent_refresh() = runTest {
        // GIVEN
        val expectedStations = listOf(mapperStation1, mapperStation2)
        every { playerController.state } returns playerState
        everySuspend { repository.getStations() } calls {
            delay(200.milliseconds)
            DomainResult.Success(listOf(station1, station2))
        }
        createViewModel()
        advanceUntilIdle()

        // WHEN
        homeViewModel.onIntent(HomeIntent.Refresh)
        runCurrent()

        // THEN
        assertTrue(homeViewModel.state.value.isLoading)
        advanceUntilIdle()
        val state = homeViewModel.state.value
        assertFalse(state.isLoading)
        assertEquals(expectedStations, state.stations)
    }

    @Test
    fun on_intent_refresh_after_failure_clears_error() = runTest {
        // GIVEN
        val expectedStations = listOf(mapperStation1, mapperStation2)
        var shouldFail = true
        every { playerController.state } returns playerState
        everySuspend { repository.getStations() } calls {
            delay(200.milliseconds)
            if (shouldFail) DomainResult.Failure(DomainError.Unknown)
            else DomainResult.Success(listOf(station1, station2))
        }
        createViewModel()
        advanceUntilIdle()
        shouldFail = false

        // WHEN
        homeViewModel.onIntent(HomeIntent.Refresh)
        runCurrent()

        // THEN
        assertTrue(homeViewModel.state.value.isLoading)
        assertNull(homeViewModel.state.value.error)
        advanceUntilIdle()
        val state = homeViewModel.state.value
        assertFalse(state.isLoading)
        assertNull(state.error)
        assertEquals(expectedStations, state.stations)
    }

    @Test
    fun on_intent_refresh_failure_keeps_stations() = runTest {
        // GIVEN
        val expectedStations = listOf(mapperStation1, mapperStation2)
        var shouldFail = false
        every { playerController.state } returns playerState
        everySuspend { repository.getStations() } calls {
            delay(200.milliseconds)
            if (shouldFail) DomainResult.Failure(DomainError.Unknown)
            else DomainResult.Success(listOf(station1, station2))
        }
        createViewModel()
        advanceUntilIdle()
        shouldFail = true

        // WHEN
        homeViewModel.onIntent(HomeIntent.Refresh)
        runCurrent()

        // THEN
        assertTrue(homeViewModel.state.value.isLoading)
        advanceUntilIdle()
        val state = homeViewModel.state.value
        assertFalse(state.isLoading)
        assertEquals(DomainError.Unknown, state.error)
        assertEquals(expectedStations, state.stations)
    }

    @Test
    fun on_intent_select_station_plays_media() = runTest {
        // GIVEN
        val expectedMedia = PlayableMedia(
            id = "124",
            title = "France info",
            streamUrl = "www.fi.com",
            brand = StationBrand.FranceInfo
        )
        every { playerController.state } returns playerState
        every { playerController.play(any()) } returns Unit
        everySuspend { repository.getStations() } calls {
            delay(200.milliseconds)
            DomainResult.Success(listOf(station1, station2))
        }
        createViewModel()
        advanceUntilIdle()

        // WHEN
        homeViewModel.onIntent(HomeIntent.SelectStation("124"))

        // THEN
        verify { playerController.play(expectedMedia) }
    }

    @Test
    fun on_player_playing_updates_station_and_halo() = runTest {
        // GIVEN
        val expectedStations = listOf(
            mapperStation1.copy(
                actionButtonState = mapperStation1.actionButtonState.copy(status = PlaybackStatus.Playing)
            ),
            mapperStation2
        )
        every { playerController.state } returns playerState
        everySuspend { repository.getStations() } calls {
            delay(200.milliseconds)
            DomainResult.Success(listOf(station1, station2))
        }
        createViewModel()
        advanceUntilIdle()

        // WHEN
        playerState.value = PlayerState.Playing(
            PlayableMedia(
                id = "124",
                title = "France info",
                streamUrl = "www.fi.com",
                brand = StationBrand.FranceInfo
            )
        )
        runCurrent()

        // THEN
        val state = homeViewModel.state.value
        assertEquals(expectedStations, state.stations)
        assertEquals(StationColors.FranceInfo, state.haloColor)
    }

    @AfterTest
    fun after() {
        Dispatchers.resetMain()
    }

    private fun createViewModel() {
        homeViewModel = HomeViewModel(
            getStationsUseCase,
            playerController,
            homeStationsMapper,
            playableMediaMapper
        )
    }
}
