package com.prashant.seekho_android_test.domain.repository

import com.prashant.seekho_android_test.domain.common.Resource
import com.prashant.seekho_android_test.domain.model.Anime
import com.prashant.seekho_android_test.domain.model.AnimeDetail
import kotlinx.coroutines.flow.Flow

interface AnimeRepository {
    fun getTopAnime(
        forceRefresh: Boolean = false
    ): Flow<Resource<List<Anime>>>

    fun getAnimeDetail(
        id: Int,
        forceRefresh: Boolean = false
    ): Flow<Resource<AnimeDetail?>>

    fun observeTopAnime(): Flow<List<Anime>>
    suspend fun refreshTopAnime()

    suspend fun loadMoreTopAnime(page: Int): Boolean

    fun observeAnimeDetail(id: Int): Flow<AnimeDetail?>
    suspend fun refreshAnimeDetail(id: Int)
}
