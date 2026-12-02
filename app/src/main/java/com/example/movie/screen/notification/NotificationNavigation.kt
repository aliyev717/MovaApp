package com.example.movie.screen.notification

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.movie.navigation.Route

fun NavGraphBuilder.notificationNavigation(navController: NavController) {
    composable(route = Route.NotificationRoute.route) {

        val viewModel: NotificationViewModel = hiltViewModel()
        val state by viewModel.uiState.collectAsState()

        LaunchedEffect(Unit) {
            viewModel.onEvent(NotificationEvent.LoadMovies(1))
        }

        NotificationScreen(state = state)
    }
}