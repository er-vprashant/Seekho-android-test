package com.prashant.seekho_android_test.ui.top

import com.prashant.seekho_android_test.domain.model.Anime
import com.prashant.seekho_android_test.ui.common.ResultState

data class TopAnimeUiState(
    val topAnime: ResultState<List<Anime>> = ResultState.Loading,
    val isLoadingMore: Boolean = false,
    val canLoadMore: Boolean = true,
    val currentPage: Int = 1
)
