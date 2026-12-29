package com.plcoding.habittracker.core.designsystem.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.plcoding.habittracker.core.designsystem.theme.HabitTrackerTheme

@Composable
fun AppProgressBar(
    progress: () -> Float,
    modifier: Modifier = Modifier
) {
    LinearProgressIndicator(
        progress = progress,
        modifier = modifier.height(5.dp),
        color = MaterialTheme.colorScheme.primary,
        trackColor = MaterialTheme.colorScheme.surface,
        strokeCap = StrokeCap.Round,
        // A negative gap lets the track continue below the indicator.
        gapSize = (-5).dp,
        drawStopIndicator = {}
    )
}

@Preview(name = "Empty")
@Composable
private fun AppProgressBarEmptyPreview() {
    HabitTrackerTheme {
        AppProgressBar(progress = { 0f }, modifier = Modifier.fillMaxWidth())
    }
}

@Preview(name = "Partial")
@Composable
private fun AppProgressBarPartialPreview() {
    HabitTrackerTheme {
        AppProgressBar(progress = { 5 / 7f }, modifier = Modifier.fillMaxWidth())
    }
}

@Preview(name = "Full")
@Composable
private fun AppProgressBarFullPreview() {
    HabitTrackerTheme {
        AppProgressBar(progress = { 1f }, modifier = Modifier.fillMaxWidth())
    }
}
