package com.example.movie.screen.actors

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

fun NavGraphBuilder.actorNavigation(navController: NavController) {
    composable(
        route = Route.ActorRoute.route,
        arguments = listOf(
            navArgument("actorId") { type = NavType.IntType }
        )
    ) {

        val viewModel: ActorsViewModel = hiltViewModel()
        val state by viewModel.uiState.collectAsState()

        LaunchedEffect(Unit) {
            viewModel.onEvent(ActorEvent.GetActor)
        }

        ActorScreen(state = state, viewModel::onEvent)
    }
}