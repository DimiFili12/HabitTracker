package com.plcoding.habittracker.core.designsystem.util

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.unit.dp

private val WideWindowMinWidth = 600.dp

/** True for landscape phones and tablets, which get their own layouts. */
@Composable
fun isWideWindow(): Boolean {
    val widthPx = LocalWindowInfo.current.containerSize.width
    return with(LocalDensity.current) { widthPx.toDp() } >= WideWindowMinWidth
}
