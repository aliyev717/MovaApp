package com.example.movie.screen.reset_password

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.movie.navigation.Route

fun NavGraphBuilder.resetNavigation(navController: NavController) {
    composable(route = Route.ResetRoute.route) {

        val viewModel: ResetPasswordViewModel = hiltViewModel()

        val state by viewModel.uiState.collectAsState()


        LaunchedEffect(Unit) {
            viewModel.effect.collect { effect ->
                when (effect) {
                    ResetPasswordEffect.NavigateToLogin -> {
                        navController.navigate(Route.LoginRoute.route) {
                            popUpTo(Route.LoginRoute.route) {
                                inclusive = true
                            }
                        }
                    }
                }
            }
        }

        ResetPasswordScreen(
            state = state,
            viewModel::onEvent,
            onBackClick = { navController.popBackStack() })
    }
}