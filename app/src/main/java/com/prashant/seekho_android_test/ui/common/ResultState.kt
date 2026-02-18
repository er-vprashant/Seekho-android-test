package com.prashant.seekho_android_test.ui.common

sealed class ResultState<out T> {
    data object Loading : ResultState<Nothing>()
    data class Success<T>(val data: T) : ResultState<T>()
    data class Error(val message: UiText) : ResultState<Nothing>()
}
