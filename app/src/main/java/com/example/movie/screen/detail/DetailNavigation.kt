package com.example.movie.screen.detail

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.movie.navigation.Route

fun NavGraphBuilder.detailNavigation(navController: NavController) {
    composable(
        route = Route.DetailRoute.route,
        arguments = listOf(
            navArgument("movieId") { type = NavType.IntType }
        )
    ) {
        val viewModel: DetailViewModel = hiltViewModel()
        val state by viewModel.uiState.collectAsState()

        LaunchedEffect(Unit) {
            viewModel.onEvent(DetailEvent.GetMovie)
            viewModel.onEvent(DetailEvent.GetMovieTrailer)
            viewModel.onEvent(DetailEvent.GetMovieCredits)
        }

        DetailScreen(
            state = state, viewModel::onEvent, onClick = { actorId ->
                navController.navigate(Route.ActorRoute.createRoute(actorId))
            },
            onCommentClick = { movieId ->
                navController.navigate(Route.CommentRoute.createRoute(movieId))
            })
    }
}