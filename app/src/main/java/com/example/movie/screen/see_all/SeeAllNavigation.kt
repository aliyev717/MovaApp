package com.example.movie.screen.see_all

import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.movie.navigation.Route

fun NavGraphBuilder.seeAllNavigation(navController: NavController) {
    composable(
        route = Route.SeeAllRoute.route,
        arguments = listOf(
            navArgument("section") { type = NavType.StringType }
        )
    ) {
        val viewModel: SeeAllViewModel = hiltViewModel()
        val state by viewModel.uiState.collectAsState() // state-i Home-da necə alırsansa, eyni cür yaz
        SeeAllScreen(state = state, viewModel::onEvent)
    }
}