package com.github.soundpodnuevo.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class DownloadedSong(
    @PrimaryKey val id: String,
    val downloadedAt: Long = System.currentTimeMillis()
)
