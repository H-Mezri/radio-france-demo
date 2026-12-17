package com.mezri.radiofrance.feature.home.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mezri.radiofrance.core.domain.DomainResult
import com.mezri.radiofrance.core.player.PlayerController
import com.mezri.radiofrance.feature.home.domain.GetStationsUseCase
import com.mezri.radiofrance.feature.home.domain.Station
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

internal class HomeViewModel(
    private val getStationsUseCase: GetStationsUseCase,
    private val playerController: PlayerController,
    private val homeStationsMapper: HomeStationsMapper,
    private val playableMediaMapper: PlayableMediaMapper,
) : ViewModel() {

    private val _state = MutableStateFlow(HomeUiState())
    val state = _state.asStateFlow()
    private var stations: List<Station> = emptyList()

    init {
        loadStations()
        listenToPlayer()
    }

    fun onIntent(intent: HomeIntent) {
        when (intent) {
            HomeIntent.Refresh -> loadStations()
            is HomeIntent.SelectStation -> {
                val station = stations.find { it.id == intent.stationId }
                station?.let {
                    playerController.play(playableMediaMapper.mapToPlayableMedia(station))
                }
            }
        }
    }

    private fun loadStations() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            when (val result = getStationsUseCase()) {
                is DomainResult.Success -> {
                    stations = result.value
                    val playerState = playerController.state.value
                    _state.update {
                        it.copy(
                            stations = homeStationsMapper.map(
                                stations = stations,
                                playerState = playerState
                            ),
                            haloColor = homeStationsMapper.mapHalo(
                                stations = stations,
                                playerState = playerState
                            ),
                            isLoading = false,
                        )
                    }
                }

                is DomainResult.Failure -> _state.update {
                    it.copy(isLoading = false, error = result.error)
                }
            }
        }
    }

    private fun listenToPlayer() {
        viewModelScope.launch {
            playerController.state.collect { playerState ->
                _state.update {
                    it.copy(
                        stations = homeStationsMapper.map(
                            stations = stations,
                            playerState = playerState
                        ),
                        haloColor = homeStationsMapper.mapHalo(
                            stations = stations,
                            playerState = playerState
                        )
                    )
                }
            }
        }
    }
}