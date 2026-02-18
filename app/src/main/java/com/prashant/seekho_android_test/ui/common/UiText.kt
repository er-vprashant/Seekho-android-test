package com.prashant.seekho_android_test.ui.common

sealed class UiText {
    data class Dynamic(val value: String) : UiText()
}
