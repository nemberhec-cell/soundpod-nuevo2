package com.github.soundpodnuevo.enums

import androidx.annotation.StringRes
import com.github.soundpodnuevo.R

enum class QuickPicksSource(
    @StringRes val resourceId: Int
) {
    Default(
        resourceId = R.string.defualt,
    ),
    Custom(
        resourceId = R.string.custom,
    )
}
