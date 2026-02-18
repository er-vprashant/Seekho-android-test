package com.prashant.seekho_android_test.ui.navigation

object Routes {
    const val TOP = "top"
    const val DETAIL = "detail"

    const val ANIME_ID_ARG = "animeId"

    fun detailRoute(animeId: Int) = "$DETAIL/$animeId"
    const val detailPattern = "$DETAIL/{$ANIME_ID_ARG}"
}
