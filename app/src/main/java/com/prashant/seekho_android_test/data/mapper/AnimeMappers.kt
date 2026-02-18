package com.prashant.seekho_android_test.data.mapper

import com.prashant.seekho_android_test.data.local.entity.AnimeEntity
import com.prashant.seekho_android_test.data.local.entity.AnimeDetailEntity
import com.prashant.seekho_android_test.data.remote.dto.AnimeDto
import com.prashant.seekho_android_test.domain.model.Anime
import com.prashant.seekho_android_test.domain.model.AnimeDetail

fun AnimeDto.toTopEntity(): AnimeEntity {
    val imageUrl = images?.jpg?.imageUrl
    return AnimeEntity(
        id = malId,
        title = title.orEmpty(),
        imageUrl = imageUrl,
        score = score,
        episodes = episodes
    )
}

fun AnimeDto.toDetailEntity(): AnimeDetailEntity {
    val imageUrl = images?.jpg?.imageUrl
    val genreNames = genres.orEmpty().mapNotNull { it.name?.trim() }.filter { it.isNotBlank() }
    return AnimeDetailEntity(
        id = malId,
        title = title.orEmpty(),
        imageUrl = imageUrl,
        trailerUrl = trailer?.url,
        score = score,
        episodes = episodes,
        synopsis = synopsis,
        genres = genreNames
    )
}

fun AnimeEntity.toAnime(): Anime = Anime(
    id = id,
    title = title,
    imageUrl = imageUrl,
    score = score,
    episodes = episodes
)

fun AnimeDetailEntity.toAnimeDetail(): AnimeDetail = AnimeDetail(
    id = id,
    title = title,
    imageUrl = imageUrl,
    trailerUrl = trailerUrl,
    score = score,
    episodes = episodes,
    synopsis = synopsis,
    genres = genres
)
