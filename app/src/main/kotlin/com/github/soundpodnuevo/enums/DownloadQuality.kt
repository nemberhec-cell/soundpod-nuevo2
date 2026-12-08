package com.github.soundpodnuevo.enums

import androidx.annotation.StringRes
import com.github.soundpodnuevo.R

enum class DownloadQuality(@get:StringRes val resourceId: Int) {
    Low(R.string.download_quality_low),
    Medium(R.string.download_quality_medium),
    High(R.string.download_quality_high)
}
