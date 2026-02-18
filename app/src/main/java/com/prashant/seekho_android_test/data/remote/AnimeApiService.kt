package com.prashant.seekho_android_test.data.remote

import com.prashant.seekho_android_test.data.remote.dto.AnimeDetailResponse
import com.prashant.seekho_android_test.data.remote.dto.TopAnimeResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface AnimeApiService {
    @GET("v4/top/anime")
    suspend fun getTopAnime(
        @Query("page") page: Int
    ): Response<TopAnimeResponse>

    @GET("v4/anime/{id}")
    suspend fun getAnimeDetail(
        @Path("id") id: Int
    ): Response<AnimeDetailResponse>
}
