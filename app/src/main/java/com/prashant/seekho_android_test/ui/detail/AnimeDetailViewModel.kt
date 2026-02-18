package com.prashant.seekho_android_test.ui.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.prashant.seekho_android_test.domain.network.NetworkMonitor
import com.prashant.seekho_android_test.domain.usecase.GetAnimeDetailUseCase
import com.prashant.seekho_android_test.domain.usecase.RefreshAnimeDetailUseCase
import com.prashant.seekho_android_test.ui.common.ResultState
import com.prashant.seekho_android_test.ui.common.UiText
import com.prashant.seekho_android_test.ui.navigation.Routes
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
class AnimeDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getAnimeDetailUseCase: GetAnimeDetailUseCase,
    private val refreshAnimeDetailUseCase: RefreshAnimeDetailUseCase,
    private val networkMonitor: NetworkMonitor
) : ViewModel() {

    private val animeId: Int = checkNotNull(savedStateHandle[Routes.ANIME_ID_ARG])

    private val _state = MutableStateFlow(AnimeDetailUiState())
    val state: StateFlow<AnimeDetailUiState> = _state.asStateFlow()

    private var refreshJob: Job? = null

    init {
        observeDetail()
        observeNetwork()
        if (networkMonitor.isOnline.value) {
            refresh()
        }
    }

    private fun observeDetail() {
        viewModelScope.launch {
            getAnimeDetailUseCase(animeId)
                .catch { e ->
                    _state.update {
                        it.copy(
                            detail = ResultState.Error(
                                UiText.Dynamic(e.message ?: "Something went wrong")
                            )
                        )
                    }
                }
                .collectLatest { detail ->
                    _state.update { it.copy(detail = ResultState.Success(detail)) }
                }
        }
    }

    fun refresh() {
        if (refreshJob?.isActive == true) return
        refreshJob = viewModelScope.launch {
            _state.update { it.copy(detail = ResultState.Loading) }
            try {
                refreshAnimeDetailUseCase(animeId)
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        detail = ResultState.Error(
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
