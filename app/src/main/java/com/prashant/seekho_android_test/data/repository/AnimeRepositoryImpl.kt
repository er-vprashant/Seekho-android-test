package com.prashant.seekho_android_test.data.repository

import com.prashant.seekho_android_test.data.local.AnimeDao
import com.prashant.seekho_android_test.data.mapper.toAnime
import com.prashant.seekho_android_test.data.mapper.toAnimeDetail
import com.prashant.seekho_android_test.data.mapper.toDetailEntity
import com.prashant.seekho_android_test.data.mapper.toTopEntity
import com.prashant.seekho_android_test.data.remote.AnimeApiService
import com.prashant.seekho_android_test.data.remote.ApiException
import com.prashant.seekho_android_test.data.remote.ApiResult
import com.prashant.seekho_android_test.data.remote.safeApiCall
import com.prashant.seekho_android_test.domain.common.Resource
import com.prashant.seekho_android_test.domain.model.Anime
import com.prashant.seekho_android_test.domain.model.AnimeDetail
import com.prashant.seekho_android_test.domain.repository.AnimeRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.channelFlow
import javax.inject.Inject

class AnimeRepositoryImpl @Inject constructor(
    private val api: AnimeApiService,
    private val animeDao: AnimeDao
) : AnimeRepository {

    override fun getTopAnime(forceRefresh: Boolean): Flow<Resource<List<Anime>>> = channelFlow {
        val cachedEntities = animeDao.getTopAnime().first()
        val cached = cachedEntities.map { it.toAnime() }
        send(Resource.Loading(data = cached))

        if (forceRefresh || cachedEntities.isEmpty()) {
            val errorMessage = refreshTopAnimeSafely()
            if (errorMessage != null) {
                send(Resource.Error(message = errorMessage, data = cached))
            }
        }

        val job = launch {
            animeDao.getTopAnime()
                .map { list -> list.map { it.toAnime() } }
                .collect { list ->
                    send(Resource.Success(list))
                }
        }

        awaitClose { job.cancel() }
    }

    override fun getAnimeDetail(id: Int, forceRefresh: Boolean): Flow<Resource<AnimeDetail?>> = channelFlow {
        val cachedEntity = animeDao.getAnimeDetailById(id).first()
        val cached = cachedEntity?.toAnimeDetail()
        send(Resource.Loading(data = cached))

        if (forceRefresh || cachedEntity == null) {
            val errorMessage = refreshAnimeDetailSafely(id)
            if (errorMessage != null) {
                send(Resource.Error(message = errorMessage, data = cached))
            }
        }

        val job = launch {
            animeDao.getAnimeDetailById(id)
                .map { it?.toAnimeDetail() }
                .collect { detail ->
                    send(Resource.Success(detail))
                }
        }

        awaitClose { job.cancel() }
    }

    override fun observeTopAnime(): Flow<List<Anime>> =
        animeDao.getTopAnime().map { list -> list.map { it.toAnime() } }

    override suspend fun refreshTopAnime() {
        when (val result = safeApiCall { api.getTopAnime(page = 1) }) {
            is ApiResult.Success -> {
                val items = result.data.data.orEmpty().map { it.toTopEntity() }
                animeDao.replaceTopAnime(items)
            }

            is ApiResult.HttpError -> throw ApiException(result.message ?: "HTTP ${result.code}")
            is ApiResult.NetworkError -> throw ApiException(result.throwable.message ?: "Network error")
            is ApiResult.UnknownError -> throw ApiException(result.throwable.message ?: "Unknown error")
        }
    }

    override suspend fun loadMoreTopAnime(page: Int): Boolean {
        if (page <= 1) return true

        return when (val result = safeApiCall { api.getTopAnime(page = page) }) {
            is ApiResult.Success -> {
                val items = result.data.data.orEmpty().map { it.toTopEntity() }
                if (items.isNotEmpty()) {
                    animeDao.insertTopAnime(items)
                }
                result.data.pagination?.hasNextPage
                    ?: items.isNotEmpty()
            }

            is ApiResult.HttpError -> throw ApiException(result.message ?: "HTTP ${result.code}")
            is ApiResult.NetworkError -> throw ApiException(result.throwable.message ?: "Network error")
            is ApiResult.UnknownError -> throw ApiException(result.throwable.message ?: "Unknown error")
        }
    }

    override fun observeAnimeDetail(id: Int): Flow<AnimeDetail?> =
        animeDao.getAnimeDetailById(id).map { it?.toAnimeDetail() }

    override suspend fun refreshAnimeDetail(id: Int) {
        when (val result = safeApiCall { api.getAnimeDetail(id) }) {
            is ApiResult.Success -> {
                val dto = result.data.data ?: return
                animeDao.insertAnimeDetail(dto.toDetailEntity())
            }

            is ApiResult.HttpError -> throw ApiException(result.message ?: "HTTP ${result.code}")
            is ApiResult.NetworkError -> throw ApiException(result.throwable.message ?: "Network error")
            is ApiResult.UnknownError -> throw ApiException(result.throwable.message ?: "Unknown error")
        }
    }

    private suspend fun refreshTopAnimeSafely(): String? {
        return when (val result = safeApiCall { api.getTopAnime(page = 1) }) {
            is ApiResult.Success -> {
                val items = result.data.data.orEmpty().map { it.toTopEntity() }
                animeDao.replaceTopAnime(items)
                null
            }

            is ApiResult.HttpError -> {
                if (result.code == 429) {
                    val wait = result.retryAfterSeconds
                    if (wait != null) {
                        "Rate limited (HTTP 429). Retry after ${wait}s."
                    } else {
                        "Rate limited (HTTP 429). Please try again later."
                    }
                } else {
                    result.message ?: "HTTP ${result.code}"
                }
            }

            is ApiResult.NetworkError -> result.throwable.message ?: "Network error"
            is ApiResult.UnknownError -> result.throwable.message ?: "Unknown error"
        }
    }

    private suspend fun refreshAnimeDetailSafely(id: Int): String? {
        return when (val result = safeApiCall { api.getAnimeDetail(id) }) {
            is ApiResult.Success -> {
                val dto = result.data.data ?: return null
                animeDao.insertAnimeDetail(dto.toDetailEntity())
                null
            }

            is ApiResult.HttpError -> {
                if (result.code == 429) {
                    val wait = result.retryAfterSeconds
                    if (wait != null) {
                        "Rate limited (HTTP 429). Retry after ${wait}s."
                    } else {
                        "Rate limited (HTTP 429). Please try again later."
                    }
                } else {
                    result.message ?: "HTTP ${result.code}"
                }
            }

            is ApiResult.NetworkError -> result.throwable.message ?: "Network error"
            is ApiResult.UnknownError -> result.throwable.message ?: "Unknown error"
        }
    }
}
