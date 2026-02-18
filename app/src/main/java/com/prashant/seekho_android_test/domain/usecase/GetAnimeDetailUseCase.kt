package com.prashant.seekho_android_test.domain.usecase

import com.prashant.seekho_android_test.domain.repository.AnimeRepository

class GetAnimeDetailUseCase(
    private val repository: AnimeRepository
) {
    operator fun invoke(id: Int) = repository.observeAnimeDetail(id)
}
