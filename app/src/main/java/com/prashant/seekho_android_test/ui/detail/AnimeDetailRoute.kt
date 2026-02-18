package com.prashant.seekho_android_test.ui.detail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun AnimeDetailRoute(
    viewModel: AnimeDetailViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    AnimeDetailScreen(
        state = state,
        onRetry = viewModel::refresh
    )
}
