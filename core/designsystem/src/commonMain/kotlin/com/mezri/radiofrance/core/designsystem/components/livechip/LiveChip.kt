package com.mezri.radiofrance.core.designsystem.components.livechip

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mezri.radiofrance.core.designsystem.theme.RFTheme
import org.jetbrains.compose.resources.stringResource
import radiofrancedemo.core.designsystem.generated.resources.Res
import radiofrancedemo.core.designsystem.generated.resources.live

@Composable
fun LiveChip(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .padding(bottom = 8.dp)
            .background(color = RFTheme.colors.textPrimary, shape = CircleShape)
            .padding(horizontal = 12.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .background(color = RFTheme.colors.live, shape = CircleShape)
        )
        Text(
            text = stringResource(Res.string.live).uppercase(),
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = RFTheme.colors.background,
        )
    }
}

@Preview
@Composable
private fun PreviewLiveChip() {
    RFTheme {
        LiveChip()
    }
}
