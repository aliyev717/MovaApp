package com.example.movie.screen.mylist

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.movie.navigation.Route

fun NavGraphBuilder.myListNavigation(navController: NavController) {
    composable(route = Route.MyListRoute.route) {
        val viewModel: MyListViewModel = hiltViewModel()
        val state by viewModel.uiState.collectAsState()

        LaunchedEffect(Unit) {
            viewModel.onEvent(MyListEvent.LoadMovies)
        }

        MyListScreen(
            state = state,
            event = viewModel::onEvent,
            onExploreClick = {
                navController.navigate(Route.ExploreRoute.route)
            },
            onMovieClick = { movieId ->
                navController.navigate(Route.DetailRoute.createRoute(movieId))
            }
        )
    }
}