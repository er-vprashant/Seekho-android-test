package com.prashant.seekho_android_test.di

import com.prashant.seekho_android_test.domain.repository.AnimeRepository
import com.prashant.seekho_android_test.domain.usecase.GetAnimeDetailUseCase
import com.prashant.seekho_android_test.domain.usecase.GetTopAnimeUseCase
import com.prashant.seekho_android_test.domain.usecase.LoadMoreTopAnimeUseCase
import com.prashant.seekho_android_test.domain.usecase.RefreshAnimeDetailUseCase
import com.prashant.seekho_android_test.domain.usecase.RefreshTopAnimeUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    fun provideGetTopAnimeUseCase(repository: AnimeRepository) = GetTopAnimeUseCase(repository)

    @Provides
    fun provideRefreshTopAnimeUseCase(repository: AnimeRepository) = RefreshTopAnimeUseCase(repository)

    @Provides
    fun provideLoadMoreTopAnimeUseCase(repository: AnimeRepository) = LoadMoreTopAnimeUseCase(repository)

    @Provides
    fun provideGetAnimeDetailUseCase(repository: AnimeRepository) = GetAnimeDetailUseCase(repository)

    @Provides
    fun provideRefreshAnimeDetailUseCase(repository: AnimeRepository) = RefreshAnimeDetailUseCase(repository)
}
