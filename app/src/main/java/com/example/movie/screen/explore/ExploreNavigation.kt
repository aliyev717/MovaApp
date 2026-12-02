package com.example.movie.screen.explore

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.movie.navigation.Route

fun NavGraphBuilder.exploreNavigation(navController: NavController) {
    composable(route = Route.ExploreRoute.route) {

        val viewModel: ExploreViewModel = hiltViewModel()
        val state by viewModel.uiState.collectAsState()

        LaunchedEffect(Unit) {
            viewModel.onEvent(ExploreEvent.LoadMovies(1))
        }

        ExploreScreen(state = state, viewModel::onEvent)
    }
}