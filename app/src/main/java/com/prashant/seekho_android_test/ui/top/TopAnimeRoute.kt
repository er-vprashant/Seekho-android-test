package com.prashant.seekho_android_test.ui.top

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun TopAnimeRoute(
    onAnimeClick: (Int) -> Unit,
    viewModel: TopAnimeViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    TopAnimeScreen(
        state = state,
        onAnimeClick = onAnimeClick,
        onRetry = viewModel::refresh,
        onLoadMore = viewModel::loadMore
    )
}
