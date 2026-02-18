package com.prashant.seekho_android_test.domain.usecase

import com.prashant.seekho_android_test.domain.repository.AnimeRepository

class RefreshAnimeDetailUseCase(
    private val repository: AnimeRepository
) {
    suspend operator fun invoke(id: Int) = repository.refreshAnimeDetail(id)
}
