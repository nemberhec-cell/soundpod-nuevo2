package com.github.soundpodnuevo.viewmodels.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.github.soundpodnuevo.db
import com.github.soundpodnuevo.enums.ArtistSortBy
import com.github.soundpodnuevo.enums.SortOrder
import com.github.soundpodnuevo.models.Artist
import com.github.soundpodnuevo.utils.filterUniqueLocalArtists

class HomeArtistsViewModel : ViewModel() {
    var items: List<Artist> by mutableStateOf(emptyList())

    suspend fun loadArtists(
        sortBy: ArtistSortBy,
        sortOrder: SortOrder
    ) {
        db
            .localArtists(sortBy, sortOrder)
            .collect { items = it.filterUniqueLocalArtists() }
    }
}