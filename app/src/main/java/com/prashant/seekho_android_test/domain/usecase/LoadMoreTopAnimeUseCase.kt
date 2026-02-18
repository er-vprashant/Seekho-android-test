package com.prashant.seekho_android_test.domain.usecase

import com.prashant.seekho_android_test.domain.repository.AnimeRepository

class LoadMoreTopAnimeUseCase(
    private val repository: AnimeRepository
) {
    suspend operator fun invoke(page: Int): Boolean = repository.loadMoreTopAnime(page)
}
