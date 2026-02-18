package com.prashant.seekho_android_test.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "top_anime",
    indices = [
        Index(value = ["score"])
    ]
)
data class AnimeEntity(
    @PrimaryKey val id: Int,
    val title: String,
    val imageUrl: String?,
    val score: Double?,
    val episodes: Int?
)
