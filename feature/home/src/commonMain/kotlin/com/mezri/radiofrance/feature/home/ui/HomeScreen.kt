package com.mezri.radiofrance.feature.home.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import radiofrancedemo.feature.home.generated.resources.Res
import radiofrancedemo.feature.home.generated.resources.home_error_message
import radiofrancedemo.feature.home.generated.resources.home_retry

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    val viewModel = koinViewModel<HomeViewModel>()
    val state by viewModel.state.collectAsStateWithLifecycle()
    HomeScreen(state = state, onIntent = viewModel::onIntent, modifier = modifier)
}

@Composable
private fun HomeScreen(
    state: HomeState,
    onIntent: (HomeIntent) -> Unit,
    modifier: Modifier = Modifier
) {
    PullToRefreshBox(
        isRefreshing = state.isLoading,
        onRefresh = { onIntent(HomeIntent.Refresh) },
        modifier = modifier.fillMaxSize()
    ) {
        if (state.error != null && state.stations.isEmpty()) {
            HomeError(onRetry = { onIntent(HomeIntent.Refresh) })
        } else {
            StationList(
                stations = state.stations,
                onStationClick = { stationId -> onIntent(HomeIntent.SelectStation(stationId)) },
            )
        }
    }
}

@Composable
private fun StationList(stations: List<StationUi>, onStationClick: (String) -> Unit) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(items = stations, key = { it.id }) { station ->
            Text(text = station.name, modifier = Modifier.clickable {
                onStationClick(station.id)
            })
        }
    }
}

@Composable
private fun HomeError(onRetry: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = stringResource(Res.string.home_error_message))
        Button(onClick = onRetry) {
            Text(text = stringResource(Res.string.home_retry))
        }
    }
}

@Preview
@Composable
private fun HomeScreenPreview() {
    HomeScreen(
        state = HomeState(
            stations = listOf(
                StationUi(id = "FIP", name = "FIP"),
                StationUi(id = "FRANCEINTER", name = "France Inter"),
            ),
        ),
        onIntent = {},
    )
}