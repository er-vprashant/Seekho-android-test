package com.prashant.seekho_android_test.domain.usecase

import com.prashant.seekho_android_test.domain.repository.AnimeRepository

class GetTopAnimeUseCase(
    private val repository: AnimeRepository
) {
    operator fun invoke() = repository.observeTopAnime()
}
