package com.example.movie.screen.register

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.movie.navigation.Route

fun NavGraphBuilder.registerNavigation(navController: NavController) {
    composable(route = Route.RegisterRoute.route) {

        val viewModel: RegisterViewModel = hiltViewModel()

        val state by viewModel.uiState.collectAsState()

        LaunchedEffect(Unit) {
            viewModel.effect.collect { effect ->
                when (effect) {
                    RegisterUiEffect.NavigateToLogin -> {
                        navController.navigate(Route.ProfileRoute.route) {
                            popUpTo(Route.RegisterRoute.route) { inclusive = true }
                        }
                    }
                }
            }
        }

        RegisterScreen(
            state = state,
            viewModel::onEvent,
            onLoginClick = {
                navController.navigate(Route.LoginRoute.route) {
                    popUpTo(Route.RegisterRoute.route) { inclusive = true }
                }
            },
            onBackClick = {
                navController.popBackStack()
            })
    }
}