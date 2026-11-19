package com.example.movie.screen.profile

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.movie.navigation.Route

fun NavGraphBuilder.profileNavigation(navController: NavController) {
    composable(route = Route.ProfileRoute.route) {

        val viewModel: ProfileViewModel = hiltViewModel()

        val state by viewModel.uiState.collectAsState()

        LaunchedEffect(Unit) {
            viewModel.effect.collect { effect ->
                when (effect) {
                    ProfileEffect.NavigateToLogin -> {
                        navController.navigate(Route.LoginRoute.route) {
                            popUpTo(Route.ProfileRoute.route) {
                                inclusive = true
                            }
                        }
                    }
                }
            }
        }
        ProfileScreen(viewModel::onEvent, onBackClick = { navController.popBackStack() })
    }
}