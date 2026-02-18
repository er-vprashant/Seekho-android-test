package com.prashant.seekho_android_test.ui.detail

import com.prashant.seekho_android_test.domain.model.AnimeDetail
import com.prashant.seekho_android_test.ui.common.ResultState

data class AnimeDetailUiState(
    val detail: ResultState<AnimeDetail?> = ResultState.Loading
)
