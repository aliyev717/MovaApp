package com.example.movie.screen.home

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.movie.navigation.Route

fun NavGraphBuilder.homeNavigation(navController: NavController) {
    composable(route = Route.HomeRoute.route) {

        val viewModel: HomeViewModel = hiltViewModel()
        val state by viewModel.uiState.collectAsState()

        LaunchedEffect(Unit) {
            viewModel.onEvent(HomeEvent.GetMovie(page = 1))
            viewModel.onEvent(HomeEvent.GetNowPlaying(page = 2))
            viewModel.onEvent(HomeEvent.GetTopRated(page = 1))
        }

        HomeScreen(
            state = state,
            onSeeAllClick1 = { navController.navigate(Route.SeeAllRoute.createRoute("popular")) },
            onSeeAllClick2 = { navController.navigate(Route.SeeAllRoute.createRoute("now_playing")) },
            onClick = { navController.navigate(Route.NotificationRoute.route) },
            onMovieClick = { id ->
                navController.navigate(Route.DetailRoute.createRoute(id))
            })
    }
}