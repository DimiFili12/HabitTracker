package com.plcoding.habittracker.core.designsystem.components

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.plcoding.habittracker.core.designsystem.icons.AppIcons
import com.plcoding.habittracker.core.designsystem.theme.HabitTrackerTheme

/** [containerSize] only affects the visible tile; the touch target is always at least 48dp. */
@Composable
fun AppIconButton(
    icon: Painter,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    tint: Color = MaterialTheme.colorScheme.onSurface,
    containerSize: Dp = 40.dp,
    iconSize: Dp = 20.dp
) {
    FilledTonalIconButton(
        onClick = onClick,
        modifier = modifier
            .minimumInteractiveComponentSize()
            .size(containerSize),
        shape = RoundedCornerShape(12.dp),
        colors = IconButtonDefaults.filledTonalIconButtonColors(
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = tint
        )
    ) {
        Icon(
            painter = icon,
            contentDescription = contentDescription,
            modifier = Modifier.size(iconSize)
        )
    }
}

@Preview(name = "Default")
@Composable
private fun AppIconButtonPreview() {
    HabitTrackerTheme {
        AppIconButton(icon = AppIcons.Back, contentDescription = "Back", onClick = {})
    }
}

@Preview(name = "Large, tinted")
@Composable
private fun AppIconButtonLargePreview() {
    HabitTrackerTheme {
        AppIconButton(
            icon = AppIcons.Stats,
            contentDescription = "Statistics",
            onClick = {},
            tint = MaterialTheme.colorScheme.secondary,
            containerSize = 44.dp,
            iconSize = 22.dp
        )
    }
}
