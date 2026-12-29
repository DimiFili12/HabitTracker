package com.plcoding.habittracker.core.designsystem.components.layouts

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.plcoding.habittracker.core.designsystem.theme.HabitTrackerTheme
import com.plcoding.habittracker.core.designsystem.util.isWideWindow

/** Stacks both panes in one scrolling column, or puts them side by side on wide windows. */
@Composable
fun AppAdaptiveTwoPaneLayout(
    startPane: @Composable ColumnScope.() -> Unit,
    endPane: @Composable ColumnScope.() -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(),
    spacing: Dp = 24.dp
) {
    if (isWideWindow()) {
        val layoutDirection = LocalLayoutDirection.current
        Row(
            modifier = modifier
                .fillMaxSize()
                .padding(
                    start = contentPadding.calculateStartPadding(layoutDirection),
                    end = contentPadding.calculateEndPadding(layoutDirection)
                ),
            horizontalArrangement = Arrangement.spacedBy(spacing)
        ) {
            listOf(startPane, endPane).forEach { pane ->
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(
                            top = contentPadding.calculateTopPadding(),
                            bottom = contentPadding.calculateBottomPadding()
                        ),
                    content = pane
                )
            }
        }
    } else {
        Column(
            modifier = modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(contentPadding),
            verticalArrangement = Arrangement.spacedBy(spacing)
        ) {
            Column(content = startPane)
            Column(content = endPane)
        }
    }
}

@Preview(name = "Portrait phone", device = "spec:width=375dp,height=700dp")
@Preview(name = "Landscape phone", device = "spec:width=800dp,height=375dp")
@Composable
private fun AppAdaptiveTwoPaneLayoutPreview() {
    HabitTrackerTheme {
        AppAdaptiveTwoPaneLayout(
            startPane = { Text(text = "Start pane") },
            endPane = { Text(text = "End pane") }
        )
    }
}
