package com.github.soundpodnuevo.viewmodels.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.github.soundpodnuevo.db
import com.github.soundpodnuevo.enums.AlbumSortBy
import com.github.soundpodnuevo.enums.SortOrder
import com.github.soundpodnuevo.models.Album
import com.github.soundpodnuevo.utils.filterUniqueLocalAlbums

class HomeAlbumsViewModel : ViewModel() {
    var items: List<Album> by mutableStateOf(emptyList())

    suspend fun loadAlbums(
        sortBy: AlbumSortBy,
        sortOrder: SortOrder
    ) {
        db
            .localAlbums(sortBy, sortOrder)
            .collect { items = it.filterUniqueLocalAlbums() }
    }
}