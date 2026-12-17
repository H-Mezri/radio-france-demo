package com.mezri.radiofrance.core.designsystem.components.stationlogo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mezri.radiofrance.core.designsystem.theme.RFTheme
import com.mezri.radiofrance.core.designsystem.theme.StationColors

@Composable
fun StationLogo(state: StationLogoState, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.size(48.dp)
            .background(color = state.color, shape = RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = state.title,
            modifier = Modifier.padding(4.dp),
            color = RFTheme.colors.textPrimary,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black),
            textAlign = TextAlign.Center,
        )
    }
}

@Preview
@Composable
private fun PreviewStationLogo() {
    RFTheme {
        StationLogo(StationLogoState(title = "FM", color = StationColors.FranceMusique))
    }
}
