package com.github.soundpodnuevo.ui.screens.favorites

import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.github.soundpodnuevo.LocalPlayerPadding
import com.github.soundpodnuevo.LocalPlayerServiceBinder
import com.github.soundpodnuevo.R
import com.github.soundpodnuevo.models.LocalMenuState
import com.github.soundpodnuevo.models.Song
import com.github.soundpodnuevo.ui.components.InHistoryMediaItemMenu
import com.github.soundpodnuevo.ui.components.common.SettingsCard
import com.github.soundpodnuevo.ui.components.common.StaticScreenLayout
import com.github.soundpodnuevo.ui.components.common.SortingHeader
import com.github.soundpodnuevo.ui.items.LocalSongItem
import com.github.soundpodnuevo.utils.asMediaItem
import com.github.soundpodnuevo.utils.forcePlayAtIndex
import com.github.soundpodnuevo.viewmodels.favorites.FavoritesViewModel
import com.github.soundpodnuevo.enums.SongSortBy

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun FavoriteTracksScreen(
    onBackClick: () -> Unit,
    onGoToAlbum: (String) -> Unit,
    onGoToArtist: (String) -> Unit,
    viewModel: FavoritesViewModel = viewModel()
) {
    val binder = LocalPlayerServiceBinder.current
    val menuState = LocalMenuState.current
    val playerPadding = LocalPlayerPadding.current
    val songs = viewModel.favoriteSongs

    StaticScreenLayout(
        title = stringResource(R.string.favorite_tracks),
        onBackClick = onBackClick,
        scrollable = false,
        horizontalPadding = 0.dp
    ) {
        SettingsCard {
            LazyColumn(
                contentPadding = PaddingValues(top = 12.dp, bottom = playerPadding + 16.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                item(key = "header") {
                    SortingHeader(
                        sortBy = viewModel.sortBy,
                        changeSortBy = { viewModel.sortBy = it },
                        sortByEntries = SongSortBy.entries.toList(),
                        onPlayClick = {
                            binder?.stopRadio()
                            binder?.player?.forcePlayAtIndex(songs.map(Song::asMediaItem), 0)
                        },
                        onShuffleClick = {
                            binder?.stopRadio()
                            binder?.player?.forcePlayAtIndex(songs.shuffled().map(Song::asMediaItem), 0)
                        }
                    )
                }

                itemsIndexed(
                    items = songs,
                    key = { _, song -> song.id }
                ) { index, song ->
                    LocalSongItem(
                        song = song,
                        onClick = {
                            binder?.stopRadio()
                            binder?.player?.forcePlayAtIndex(
                                songs.map(Song::asMediaItem),
                                index
                            )
                        },
                        onLongClick = {
                            menuState.display {
                                InHistoryMediaItemMenu(
                                    song = song,
                                    onDismiss = menuState::hide,
                                    onGoToAlbum = onGoToAlbum,
                                    onGoToArtist = onGoToArtist
                                )
                            }
                        }
                    )
                }
            }
        }
    }
}
