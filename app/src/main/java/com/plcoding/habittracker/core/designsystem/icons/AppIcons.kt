package com.plcoding.habittracker.core.designsystem.icons

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import com.plcoding.habittracker.R

object AppIcons {
    val Add: Painter @Composable get() = painterResource(R.drawable.ic_add)
    val Back: Painter @Composable get() = painterResource(R.drawable.ic_back)
    val Check: Painter @Composable get() = painterResource(R.drawable.ic_check)
    val Star: Painter @Composable get() = painterResource(R.drawable.ic_star)
    val Stats: Painter @Composable get() = painterResource(R.drawable.ic_stats)
}
