package com.prashant.seekho_android_test.domain.model

data class AnimeDetail(
    val id: Int,
    val title: String,
    val imageUrl: String?,
    val trailerUrl: String?,
    val score: Double?,
    val episodes: Int?,
    val synopsis: String?,
    val genres: List<String>
)
