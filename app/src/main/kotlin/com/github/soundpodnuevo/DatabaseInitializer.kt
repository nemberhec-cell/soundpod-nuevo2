package com.github.soundpodnuevo

import android.content.Context
import androidx.room.AutoMigration
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.github.soundpodnuevo.database.Converters
import com.github.soundpodnuevo.database.From10To11Migration
import com.github.soundpodnuevo.database.From11To12Migration
import com.github.soundpodnuevo.database.From14To15Migration
import com.github.soundpodnuevo.database.From20To21Migration
import com.github.soundpodnuevo.database.From21To22Migration
import com.github.soundpodnuevo.database.From22To23Migration
import com.github.soundpodnuevo.database.From23To24Migration
import com.github.soundpodnuevo.database.From3To4Migration
import com.github.soundpodnuevo.database.From7To8Migration
import com.github.soundpodnuevo.database.From8To9Migration
import com.github.soundpodnuevo.models.Album
import com.github.soundpodnuevo.models.Artist
import com.github.soundpodnuevo.models.DownloadedSong
import com.github.soundpodnuevo.models.Event
import com.github.soundpodnuevo.models.Format
import com.github.soundpodnuevo.models.Lyrics
import com.github.soundpodnuevo.models.Playlist
import com.github.soundpodnuevo.models.PrecachedSong
import com.github.soundpodnuevo.models.QueuedMediaItem
import com.github.soundpodnuevo.models.SearchQuery
import com.github.soundpodnuevo.models.Song
import com.github.soundpodnuevo.models.SongAlbumMap
import com.github.soundpodnuevo.models.SongArtistMap
import com.github.soundpodnuevo.models.SongCredits
import com.github.soundpodnuevo.models.SongLikeData
import com.github.soundpodnuevo.models.SongPlaylistMap
import com.github.soundpodnuevo.models.SortedSongPlaylistMap

@androidx.room.Database(
    entities = [
        Song::class, SongPlaylistMap::class, Playlist::class, Artist::class,
        SongArtistMap::class, Album::class, SongAlbumMap::class, SearchQuery::class,
        QueuedMediaItem::class, Format::class, Event::class, Lyrics::class,
        PrecachedSong::class, DownloadedSong::class, SongLikeData::class,
        SongCredits::class
    ],
    views = [SortedSongPlaylistMap::class],
    version = 34,
    exportSchema = true,
    autoMigrations = [
        AutoMigration(from = 1, to = 2),
        AutoMigration(from = 2, to = 3),
        AutoMigration(from = 3, to = 4, spec = From3To4Migration::class),
        AutoMigration(from = 4, to = 5),
        AutoMigration(from = 5, to = 6),
        AutoMigration(from = 6, to = 7),
        AutoMigration(from = 7, to = 8, spec = From7To8Migration::class),
        AutoMigration(from = 9, to = 10),
        AutoMigration(from = 11, to = 12, spec = From11To12Migration::class),
        AutoMigration(from = 12, to = 13),
        AutoMigration(from = 13, to = 14),
        AutoMigration(from = 15, to = 16),
        AutoMigration(from = 16, to = 17),
        AutoMigration(from = 17, to = 18),
        AutoMigration(from = 18, to = 19),
        AutoMigration(from = 19, to = 20),
        AutoMigration(from = 20, to = 21, spec = From20To21Migration::class),
        AutoMigration(from = 21, to = 22, spec = From21To22Migration::class),
        AutoMigration(from = 24, to = 25),
        AutoMigration(from = 25, to = 26),
        AutoMigration(from = 26, to = 27),
        AutoMigration(from = 27, to = 28),
        AutoMigration(from = 28, to = 29),
        AutoMigration(from = 29, to = 30),
        AutoMigration(from = 30, to = 31),
        AutoMigration(from = 31, to = 32),
        AutoMigration(from = 32, to = 33),
        AutoMigration(from = 33, to = 34),
    ],
)
@TypeConverters(Converters::class)
abstract class DatabaseInitializer : RoomDatabase() {

    abstract fun database(): Database

    companion object {
        @Volatile
        private var INSTANCE: DatabaseInitializer? = null

        fun get(context: Context): DatabaseInitializer {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    DatabaseInitializer::class.java,
                    "data.db"
                )
                    .addMigrations(
                        From8To9Migration(),
                        From10To11Migration(),
                        From14To15Migration(),
                        From22To23Migration(),
                        From23To24Migration()
                    )
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
