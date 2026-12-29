package com.plcoding.habittracker.core.presentation.util

import com.plcoding.habittracker.R
import com.plcoding.habittracker.core.domain.util.DataError

fun DataError.toUiText(): UiText = UiText.StringResource(
    when (this) {
        DataError.Local.DISK_FULL -> R.string.error_disk_full
        DataError.Local.NOT_FOUND -> R.string.error_habit_not_found
        DataError.Local.UNKNOWN -> R.string.error_unknown
    }
)
