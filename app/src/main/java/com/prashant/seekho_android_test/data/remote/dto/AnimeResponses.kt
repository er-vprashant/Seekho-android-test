package com.prashant.seekho_android_test.data.remote.dto

import com.squareup.moshi.Json

data class TopAnimeResponse(
    @Json(name = "data") val data: List<AnimeDto>? = null,
    @Json(name = "pagination") val pagination: PaginationDto? = null
)

data class PaginationDto(
    @Json(name = "has_next_page") val hasNextPage: Boolean = false,
    @Json(name = "current_page") val currentPage: Int? = null,
    @Json(name = "last_visible_page") val lastVisiblePage: Int? = null
)

data class AnimeDetailResponse(
    @Json(name = "data") val data: AnimeDto? = null
)

data class AnimeDto(
    @Json(name = "mal_id") val malId: Int = 0,
    @Json(name = "title") val title: String? = null,
    @Json(name = "score") val score: Double? = null,
    @Json(name = "episodes") val episodes: Int? = null,
    @Json(name = "synopsis") val synopsis: String? = null,
    @Json(name = "images") val images: ImagesDto? = null,
    @Json(name = "genres") val genres: List<GenreDto>? = null,
    @Json(name = "trailer") val trailer: TrailerDto? = null
)

data class GenreDto(
    @Json(name = "name") val name: String? = null
)

data class TrailerDto(
    @Json(name = "url") val url: String? = null
)

data class ImagesDto(
    @Json(name = "jpg") val jpg: JpgDto? = null
)

data class JpgDto(
    @Json(name = "image_url") val imageUrl: String? = null
)
