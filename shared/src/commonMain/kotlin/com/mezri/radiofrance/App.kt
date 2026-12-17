package com.mezri.radiofrance

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.mezri.radiofrance.core.designsystem.theme.RFDimens
import com.mezri.radiofrance.core.designsystem.theme.RFTheme
import com.mezri.radiofrance.feature.player.ui.MiniPlayer
import com.mezri.radiofrance.navigation.HomeKey
import com.mezri.radiofrance.navigation.navSavedStateConfiguration
import org.koin.compose.navigation3.koinEntryProvider
import org.koin.core.annotation.KoinExperimentalAPI

@OptIn(KoinExperimentalAPI::class)
@Composable
fun App() {
    RFTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = RFTheme.colors.background) {
            val backStack = rememberNavBackStack(navSavedStateConfiguration, HomeKey)
            Box {
                NavDisplay(
                    backStack = backStack,
                    onBack = { backStack.removeLastOrNull() },
                    entryDecorators = listOf(
                        rememberSaveableStateHolderNavEntryDecorator(),
                        rememberViewModelStoreNavEntryDecorator(),
                    ),
                    entryProvider = koinEntryProvider(),
                )

                MiniPlayer(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .windowInsetsPadding(WindowInsets.safeDrawing)
                        .padding(RFDimens.MiniPlayerMargin)
                )
            }
        }
    }
}
