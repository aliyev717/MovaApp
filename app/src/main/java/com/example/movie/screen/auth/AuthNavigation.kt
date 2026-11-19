package com.example.movie.screen.auth

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.movie.navigation.Route


fun NavGraphBuilder.authNavigation(navController: NavController) {
    composable(route = Route.AuthRoute.route) {

        val viewModel: AuthViewModel = hiltViewModel()

        val state by viewModel.uiState.collectAsState()

        LaunchedEffect(Unit) {
            viewModel.effect.collect { effect ->
                when (effect) {
                    AuthEffect.NavigateToLogin -> {
                        navController.navigate(Route.LoginRoute.route)
                    }

                    AuthEffect.NavigateToRegister -> {
                        navController.navigate(Route.RegisterRoute.route)
                    }
                }
            }
        }

        AuthScreen(
            viewModel::onEvent,
            onBackClick = { navController.navigate(Route.OnBoardRoute.route) })
    }
}

