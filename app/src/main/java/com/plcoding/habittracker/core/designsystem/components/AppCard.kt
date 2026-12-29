package com.plcoding.habittracker.core.designsystem.components

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.plcoding.habittracker.core.designsystem.theme.HabitTrackerTheme

object AppCardDefaults {
    val Shape: Shape = RoundedCornerShape(14.dp)
}

/** Clickable only if [onClick] is set. */
@Composable
fun AppCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    shape: Shape = AppCardDefaults.Shape,
    content: @Composable ColumnScope.() -> Unit
) {
    val colors = CardDefaults.cardColors(
        containerColor = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface
    )
    if (onClick == null) {
        Card(modifier = modifier, shape = shape, colors = colors, content = content)
    } else {
        Card(
            onClick = onClick,
            modifier = modifier,
            shape = shape,
            colors = colors,
            content = content
        )
    }
}

@Preview
@Composable
private fun AppCardPreview() {
    HabitTrackerTheme {
        AppCard {
            Text(text = "Card content", modifier = Modifier.padding(16.dp))
        }
    }
}
