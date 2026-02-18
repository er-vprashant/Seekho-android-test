package com.prashant.seekho_android_test.ui.top

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.prashant.seekho_android_test.domain.network.NetworkMonitor
import com.prashant.seekho_android_test.domain.usecase.GetTopAnimeUseCase
import com.prashant.seekho_android_test.domain.usecase.LoadMoreTopAnimeUseCase
import com.prashant.seekho_android_test.domain.usecase.RefreshTopAnimeUseCase
import com.prashant.seekho_android_test.ui.common.ResultState
import com.prashant.seekho_android_test.ui.common.UiText
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TopAnimeViewModel @Inject constructor(
    private val getTopAnimeUseCase: GetTopAnimeUseCase,
    private val refreshTopAnimeUseCase: RefreshTopAnimeUseCase,
    private val loadMoreTopAnimeUseCase: LoadMoreTopAnimeUseCase,
    private val networkMonitor: NetworkMonitor
) : ViewModel() {

    private val _state = MutableStateFlow(TopAnimeUiState())
    val state: StateFlow<TopAnimeUiState> = _state.asStateFlow()

    private var refreshJob: Job? = null
    private var loadMoreJob: Job? = null

    init {
        observeTopAnime()
        observeNetwork()
        if (networkMonitor.isOnline.value) {
            refresh()
        }
    }

    private fun observeTopAnime() {
        viewModelScope.launch {
            getTopAnimeUseCase()
                .catch { e ->
                    _state.update {
                        it.copy(
                            topAnime = ResultState.Error(
                                UiText.Dynamic(e.message ?: "Something went wrong")
                            )
                        )
                    }
                }
                .collectLatest { list ->
                    _state.update { it.copy(topAnime = ResultState.Success(list)) }
                }
        }
    }

    fun loadMore() {
        val snapshot = _state.value
        if (!snapshot.canLoadMore) return
        if (snapshot.isLoadingMore) return
        if (refreshJob?.isActive == true) return
        if (loadMoreJob?.isActive == true) return

        val nextPage = snapshot.currentPage + 1
        loadMoreJob = viewModelScope.launch {
            _state.update { it.copy(isLoadingMore = true) }
            try {
                val hasMore = loadMoreTopAnimeUseCase(nextPage)
                _state.update {
                    it.copy(
                        isLoadingMore = false,
                        canLoadMore = hasMore,
                        currentPage = nextPage
                    )
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        isLoadingMore = false,
                        topAnime = ResultState.Error(
                            UiText.Dynamic(e.message ?: "Failed to load more")
                        )
                    )
                }
            }
        }
    }

    fun refresh() {
        if (refreshJob?.isActive == true) return
        refreshJob = viewModelScope.launch {
            _state.update {
                it.copy(
                    topAnime = ResultState.Loading,
                    isLoadingMore = false,
                    canLoadMore = true,
                    currentPage = 1
                )
            }
            try {
                refreshTopAnimeUseCase()
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        topAnime = ResultState.Error(
                            UiText.Dynamic(e.message ?: "Failed to refresh")
                        )
                    )
                }
            }
        }
    }

    private fun observeNetwork() {
        viewModelScope.launch {
            networkMonitor.isOnline
                .drop(1)
                .filter { it }
                .collect {
                    refresh()
                }
        }
    }
}
