package com.github.soundpodnuevo.ui.screens.home

import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.github.soundpodnuevo.LocalPlayerPadding
import com.github.soundpodnuevo.enums.AlbumSortBy
import com.github.soundpodnuevo.enums.SortOrder
import com.github.soundpodnuevo.models.Album
import com.github.soundpodnuevo.ui.components.common.SortingHeader
import com.github.soundpodnuevo.ui.items.LocalAlbumItem
import com.github.soundpodnuevo.utils.albumSortByKey
import com.github.soundpodnuevo.utils.albumSortOrderKey
import com.github.soundpodnuevo.utils.rememberPreference
import com.github.soundpodnuevo.viewmodels.home.HomeAlbumsViewModel

@ExperimentalFoundationApi
@ExperimentalAnimationApi
@Composable
fun HomeAlbums(
    onAlbumClick: (Album) -> Unit
) {
    val playerPadding = LocalPlayerPadding.current

    var sortBy by rememberPreference(albumSortByKey, AlbumSortBy.Title)
    var sortOrder by rememberPreference(albumSortOrderKey, SortOrder.Ascending)

    val viewModel: HomeAlbumsViewModel = viewModel()

    LaunchedEffect(sortBy, sortOrder) {
        viewModel.loadAlbums(
            sortBy = sortBy,
            sortOrder = sortOrder
        )
    }
    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 120.dp),
        contentPadding = PaddingValues(
            top = 12.dp,
            start = 8.dp,
            end = 8.dp,
            bottom = 16.dp + playerPadding
        ),
        verticalArrangement = Arrangement.spacedBy(4.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item(
            key = "header",
            span = { GridItemSpan(maxCurrentLineSpan) }
        ) {
            SortingHeader(
                sortBy = sortBy,
                changeSortBy = { sortBy = it },
                sortByEntries = AlbumSortBy.entries.toList()
            )
        }

        items(
            items = viewModel.items,
            key = Album::id
        ) { album ->
            LocalAlbumItem(
                modifier = Modifier.animateItem(),
                album = album,
                onClick = { onAlbumClick(album) }
            )
        }
    }
}