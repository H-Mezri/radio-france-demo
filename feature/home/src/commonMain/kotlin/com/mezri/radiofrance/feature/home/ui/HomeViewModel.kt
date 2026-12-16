package com.mezri.radiofrance.feature.home.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mezri.radiofrance.core.domain.DomainResult
import com.mezri.radiofrance.feature.home.domain.GetStationsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

internal class HomeViewModel(
    private val getStationsUseCase: GetStationsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(HomeState())
    val state = _state.asStateFlow()

    init {
        loadStations()
    }

    fun onIntent(intent: HomeIntent) {
        when (intent) {
            HomeIntent.Refresh -> loadStations()
            is HomeIntent.SelectStation -> Unit
        }
    }

    private fun loadStations() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            when (val result = getStationsUseCase()) {
                is DomainResult.Success -> _state.update {
                    it.copy(stations = result.value, isLoading = false)
                }

                is DomainResult.Failure -> _state.update {
                    it.copy(isLoading = false, error = result.error)
                }
            }
        }
    }
}