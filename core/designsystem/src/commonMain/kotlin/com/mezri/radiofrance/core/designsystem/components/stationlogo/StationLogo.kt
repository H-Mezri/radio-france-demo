package com.mezri.radiofrance.core.designsystem.components.stationlogo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mezri.radiofrance.core.designsystem.theme.RFTheme
import com.mezri.radiofrance.core.designsystem.theme.StationColors

@Composable
fun StationLogo(state: StationLogoState, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.background(color = state.color, shape = RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center,
    ) {
        BasicText(
            text = state.title,
            modifier = Modifier
                .fillMaxSize(0.7f)
                .wrapContentHeight(Alignment.CenterVertically)
                .clearAndSetSemantics {},
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Black,
                color = RFTheme.colors.textPrimary,
                textAlign = TextAlign.Center,
            ),
            maxLines = 1,
            autoSize = TextAutoSize.StepBased(minFontSize = 12.sp, maxFontSize = 186.sp),
        )
    }
}

@Preview
@Composable
private fun PreviewStationLogo() {
    RFTheme {
        StationLogo(
            state = StationLogoState(title = "FM", color = StationColors.FranceMusique),
            modifier = Modifier.size(48.dp)
        )
    }
}
