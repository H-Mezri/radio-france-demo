package com.mezri.radiofrance.feature.home.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mezri.radiofrance.core.designsystem.components.actionbutton.ActionButtonState
import com.mezri.radiofrance.core.designsystem.components.actionbutton.PlaybackStatus
import com.mezri.radiofrance.core.designsystem.components.bg.HaloBackground
import com.mezri.radiofrance.core.designsystem.components.header.ScreenHeader
import com.mezri.radiofrance.core.designsystem.components.stationcard.StationCard
import com.mezri.radiofrance.core.designsystem.components.stationcard.StationCardState
import com.mezri.radiofrance.core.designsystem.components.stationlogo.StationLogoState
import com.mezri.radiofrance.core.designsystem.theme.RFDimens
import com.mezri.radiofrance.core.designsystem.theme.RFTheme
import com.mezri.radiofrance.core.designsystem.theme.StationColors
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import radiofrancedemo.feature.home.generated.resources.Res
import radiofrancedemo.feature.home.generated.resources.home_error_message
import radiofrancedemo.feature.home.generated.resources.home_header_overline
import radiofrancedemo.feature.home.generated.resources.home_header_title
import radiofrancedemo.feature.home.generated.resources.home_retry
import radiofrancedemo.feature.home.generated.resources.home_station_radio
import radiofrancedemo.feature.home.generated.resources.home_station_webradio

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    val viewModel = koinViewModel<HomeViewModel>()
    val state by viewModel.state.collectAsStateWithLifecycle()
    HomeScreen(state = state, onIntent = viewModel::onIntent, modifier = modifier)
}

@Composable
private fun HomeScreen(
    state: HomeUiState,
    onIntent: (HomeIntent) -> Unit,
    modifier: Modifier = Modifier
) {
    HaloBackground(haloColor = state.haloColor ?: RFTheme.colors.accent) {
        PullToRefreshBox(
            isRefreshing = state.isLoading,
            onRefresh = { onIntent(HomeIntent.Refresh) },
            modifier = modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
        ) {
            if (state.error != null && state.stations.isEmpty()) {
                HomeError(onRetry = { onIntent(HomeIntent.Refresh) })
            } else {
                StationList(
                    state.stations,
                    onStationClick = { stationId -> onIntent(HomeIntent.SelectStation(stationId)) })
            }
        }
    }
}

@Composable
private fun StationList(stations: List<StationCardState>, onStationClick: (String) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            bottom = RFDimens.MiniPlayerHeight + RFDimens.MiniPlayerMargin * 2
        )
    ) {
        item(key = "header") {
            ScreenHeader(
                overline = stringResource(Res.string.home_header_overline),
                title = stringResource(Res.string.home_header_title),
            )
        }
        items(items = stations, key = { it.id }) { station ->
            StationCard(station, onClick = { onStationClick(station.id) })
        }
    }
}

@Composable
private fun HomeError(onRetry: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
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
    RFTheme {
        HomeScreen(
            state = HomeUiState(
                stations = listOf(
                    StationCardState(
                        id = "123",
                        logoState = StationLogoState("Mouv'", StationColors.Mouv),
                        title = "Mouv'",
                        subtitle = Res.string.home_station_radio,
                        actionButtonState = ActionButtonState(
                            status = PlaybackStatus.Playing,
                            stationColor = StationColors.Mouv
                        )
                    ),
                    StationCardState(
                        id = "124",
                        logoState = StationLogoState("FIP", StationColors.Fip),
                        title = "FIP",
                        subtitle = Res.string.home_station_webradio,
                        actionButtonState = ActionButtonState(
                            status = PlaybackStatus.Idle,
                            stationColor = StationColors.Fip
                        )
                    )
                ),
            ),
            onIntent = {}
        )
    }
}