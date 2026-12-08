package com.github.soundpodnuevo.ui.screens.player.layout

import androidx.compose.runtime.Composable
import com.github.soundpodnuevo.utils.PlayerLayout
import com.github.soundpodnuevo.ui.screens.player.layout.main.SoundPodPlayer
import com.github.soundpodnuevo.ui.screens.player.layout.main.SamsungMusicPlayer
import com.github.soundpodnuevo.ui.screens.player.layout.main.YoutubeMusicPlayer
import com.github.soundpodnuevo.utils.playerlayout
import com.github.soundpodnuevo.utils.rememberPreference

@Composable
fun PlayerLayout(
    expandProgress: Float,
    onGoToAlbum: (String) -> Unit,
    onGoToArtist: (String) -> Unit,
    onGoToTrackDetails: () -> Unit,
    onBack: () -> Unit,
    showPlaylist: Boolean,
    onLyricsClick: () -> Unit = {},
    onSettingsClick: () -> Unit,
    onSleepTimerClick: () -> Unit = {},
    onAddToPlaylist: () -> Unit = {},
    showLyrics: Boolean,
    onTogglePlaylist: (Boolean) -> Unit
) {
    val playerLayoutState = rememberPreference(playerlayout, PlayerLayout.SamsungMusic)

    when (playerLayoutState.value) {
        PlayerLayout.SamsungMusic -> {
            SamsungMusicPlayer(
                expandProgress = expandProgress,
                onGoToAlbum = onGoToAlbum,
                onGoToArtist = onGoToArtist,
                onTrackDetailsClick = onGoToTrackDetails,
                onAddToPlaylist = onAddToPlaylist,
                onBack = onBack,
                showPlaylist = showPlaylist,
                onSettingsClick = onSettingsClick,
                onSleepTimerClick = onSleepTimerClick,
                showLyrics = showLyrics,
                onTogglePlaylist = onTogglePlaylist

            )
        }

        PlayerLayout.YoutubeMusic -> {
            YoutubeMusicPlayer(
                onGoToAlbum = onGoToAlbum,
                onGoToArtist = onGoToArtist,
                onAddToPlaylist = onAddToPlaylist,
                onBack = onBack,
                showPlaylist = showPlaylist,
                onTogglePlaylist = onTogglePlaylist,
                onLyricsClick = onLyricsClick
            )
        }

        PlayerLayout.SoundPod -> {
            SoundPodPlayer(
                expandProgress = expandProgress,
                onGoToAlbum = onGoToAlbum,
                onGoToArtist = onGoToArtist,
                onTrackDetailsClick = onGoToTrackDetails,
                onAddToPlaylist = onAddToPlaylist,
                onBack = onBack,
                showPlaylist = showPlaylist,
                onSettingsClick = onSettingsClick,
                onSleepTimerClick = onSleepTimerClick,
                showLyrics = showLyrics,
                onTogglePlaylist = onTogglePlaylist,
            )
        }
    }
}
