package com.prashant.seekho_android_test.ui.navigation

import androidx.compose.ui.Modifier
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.prashant.seekho_android_test.ui.detail.AnimeDetailRoute
import com.prashant.seekho_android_test.ui.top.TopAnimeRoute

@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = Routes.TOP
    ) {
        composable(Routes.TOP) {
            TopAnimeRoute(
                onAnimeClick = { id -> navController.navigate(Routes.detailRoute(id)) }
            )
        }

        composable(
            route = Routes.detailPattern,
            arguments = listOf(
                navArgument(Routes.ANIME_ID_ARG) { type = NavType.IntType }
            )
        ) {
            AnimeDetailRoute()
        }
    }
}
