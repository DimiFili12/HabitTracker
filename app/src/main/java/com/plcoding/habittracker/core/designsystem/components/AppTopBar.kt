package com.plcoding.habittracker.core.designsystem.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.plcoding.habittracker.R
import com.plcoding.habittracker.core.designsystem.icons.AppIcons
import com.plcoding.habittracker.core.designsystem.theme.HabitTrackerTheme
import com.plcoding.habittracker.core.designsystem.theme.textTertiary

/**
 * Not based on Material's TopAppBar, whose fixed height clips the two-line title at large font sizes.
 *
 * @param overline Small text above the title.
 * @param onBackClick Shows a back button if set.
 */
@Composable
fun AppTopBar(
    title: String,
    modifier: Modifier = Modifier,
    overline: String? = null,
    titleStyle: TextStyle = MaterialTheme.typography.titleLarge,
    onBackClick: (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {}
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .windowInsetsPadding(
                WindowInsets.safeDrawing.only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal)
            )
            // Icon buttons bring some invisible touch padding of their own.
            .padding(
                start = if (onBackClick == null) 20.dp else 16.dp,
                top = 16.dp,
                end = 18.dp,
                bottom = 8.dp
            ),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (onBackClick != null) {
            AppIconButton(
                icon = AppIcons.Back,
                contentDescription = stringResource(R.string.cd_back),
                onClick = onBackClick
            )
        }
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            if (overline != null) {
                Text(
                    text = overline,
                    color = MaterialTheme.colorScheme.textTertiary,
                    style = MaterialTheme.typography.labelMedium
                )
            }
            Text(
                text = title,
                modifier = Modifier.semantics { heading() },
                color = MaterialTheme.colorScheme.onBackground,
                style = titleStyle
            )
        }
        actions()
    }
}

@Preview(name = "Back button")
@Composable
private fun AppTopBarPreview() {
    HabitTrackerTheme {
        AppTopBar(title = "Statistics", onBackClick = {})
    }
}

@Preview(name = "Overline and action")
@Composable
private fun AppTopBarOverlinePreview() {
    HabitTrackerTheme {
        AppTopBar(
            title = "Today",
            overline = "Monday, April 6",
            titleStyle = MaterialTheme.typography.headlineMedium,
            actions = {
                AppIconButton(
                    icon = AppIcons.Stats,
                    contentDescription = "Statistics",
                    onClick = {}
                )
            }
        )
    }
}
