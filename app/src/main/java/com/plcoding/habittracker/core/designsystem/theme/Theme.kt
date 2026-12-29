package com.plcoding.habittracker.core.designsystem.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun HabitTrackerTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = HabitTrackerColorScheme,
        typography = HabitTrackerTypography,
        content = content
    )
}

@Preview(name = "Colors")
@Composable
private fun ColorsPreview() {
    HabitTrackerTheme {
        val colors = MaterialTheme.colorScheme
        val swatches = listOf(
            "background" to colors.background,
            "surface" to colors.surface,
            "surfaceVariant" to colors.surfaceVariant,
            "surfaceBright" to colors.surfaceBright,
            "primary" to colors.primary,
            "primaryLight" to colors.primaryLight,
            "primaryContainer" to colors.primaryContainer,
            "secondary" to colors.secondary,
            "tertiary" to colors.tertiary,
            "success" to colors.success,
            "streak" to colors.streak,
            "error" to colors.error,
            "onSurface" to colors.onSurface,
            "onSurfaceVariant" to colors.onSurfaceVariant,
            "textTertiary" to colors.textTertiary,
            "outline" to colors.outline
        )
        Column(
            modifier = Modifier
                .background(colors.background)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            swatches.forEach { (name, color) ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier
                            .size(32.dp)
                            .background(color)
                    ) {}
                    Text(
                        text = name,
                        color = colors.onBackground,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}

@Preview(name = "Typography")
@Composable
private fun TypographyPreview() {
    HabitTrackerTheme {
        val typography = MaterialTheme.typography
        val styles = listOf(
            "Display / Stat 87%" to typography.headlineMedium,
            "Heading" to typography.titleLarge,
            "Title" to typography.titleMedium,
            "Habit name" to typography.titleSmall,
            "Body" to typography.bodyMedium,
            "Empty-state subtitle" to typography.bodySmall,
            "Button" to typography.labelLarge,
            "CAPTION" to typography.labelSmall
        )
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            styles.forEach { (name, style) ->
                Text(
                    text = name,
                    color = MaterialTheme.colorScheme.onBackground,
                    style = style
                )
            }
        }
    }
}
