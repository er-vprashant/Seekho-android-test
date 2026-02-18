package com.prashant.seekho_android_test.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.prashant.seekho_android_test.data.local.converter.GenreConverters
import com.prashant.seekho_android_test.data.local.entity.AnimeDetailEntity
import com.prashant.seekho_android_test.data.local.entity.AnimeEntity

@Database(
    entities = [
        AnimeEntity::class,
        AnimeDetailEntity::class
    ],
    version = 3,
    exportSchema = false
)
@TypeConverters(GenreConverters::class)
abstract class SeekhoDatabase : RoomDatabase() {
    abstract fun animeDao(): AnimeDao
}
