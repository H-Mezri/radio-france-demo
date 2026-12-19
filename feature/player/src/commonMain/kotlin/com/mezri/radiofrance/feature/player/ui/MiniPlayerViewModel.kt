package com.mezri.radiofrance.feature.player.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mezri.radiofrance.core.player.PlayerController
import com.mezri.radiofrance.core.player.PlayerState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

internal class MiniPlayerViewModel(
    private val playerController: PlayerController,
    private val miniPlayerStateMapper: MiniPlayerStateMapper,
) : ViewModel() {

    private val _state = MutableStateFlow<MiniPlayerState>(MiniPlayerState.Hidden)
    val state: StateFlow<MiniPlayerState> = _state.asStateFlow()

    private var isExpanded = false

    init {
        viewModelScope.launch {
            playerController.state.collect { playerState ->
                if (playerState is PlayerState.Idle || playerState is PlayerState.Buffering) {
                    isExpanded = false
                }
                updateState(playerState = playerState)
            }
        }
    }

    fun onIntent(intent: MiniPlayerIntent) {
        when (intent) {
            MiniPlayerIntent.TogglePlayPause -> when (playerController.state.value) {
                is PlayerState.Playing -> playerController.pause()
                is PlayerState.Paused -> playerController.resume()
                else -> Unit
            }

            MiniPlayerIntent.Close -> playerController.stop()

            MiniPlayerIntent.Collapse -> {
                isExpanded = false
                updateState(playerState = playerController.state.value)
            }

            MiniPlayerIntent.Expand -> {
                isExpanded = true
                updateState(playerState = playerController.state.value)
            }
        }
    }

    private fun updateState(playerState: PlayerState = playerController.state.value) {
        _state.value = miniPlayerStateMapper.map(playerState, isExpanded)
    }
}
