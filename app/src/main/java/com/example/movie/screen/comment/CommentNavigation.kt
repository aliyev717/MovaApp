package com.example.movie.screen.comment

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

fun NavGraphBuilder.commentNavigation(navController: NavController) {
    composable(
        route = Route.CommentRoute.route,
        arguments = listOf(
            navArgument("movieId") { type = NavType.IntType }
        )
    ) {

        val viewModel: CommentViewModel = hiltViewModel()
        val state by viewModel.uiState.collectAsState()

        LaunchedEffect(Unit) {
            viewModel.onEvent(CommentEvent.GetMovieComment)
        }

        CommentScreen(state = state, viewModel::onEvent)
    }
}