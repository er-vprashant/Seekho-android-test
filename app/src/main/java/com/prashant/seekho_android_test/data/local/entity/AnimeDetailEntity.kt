package com.prashant.seekho_android_test.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "anime_detail")
data class AnimeDetailEntity(
    @PrimaryKey val id: Int,
    val title: String,
    val imageUrl: String?,
    val trailerUrl: String?,
    val score: Double?,
    val episodes: Int?,
    val synopsis: String?,
    val genres: List<String>
)
