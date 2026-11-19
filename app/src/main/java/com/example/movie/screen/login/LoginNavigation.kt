package com.example.movie.screen.login

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.movie.navigation.Route

fun NavGraphBuilder.loginNavigation(navController: NavController) {
    composable(route = Route.LoginRoute.route) {

        val viewModel: LoginViewModel = hiltViewModel()

        val state by viewModel.uiState.collectAsState()

        LaunchedEffect(Unit) {
            viewModel.effect.collect { effect ->
                when (effect) {
                    LoginEffect.NavigateToHome -> {
                        navController.navigate(Route.HomeRoute.route) {
                            popUpTo(Route.AuthRoute.route) {
                                inclusive = true
                            }
                        }
                    }
                }
            }
        }

        LoginScreen(
            state = state,
            viewModel::onEvent,
            onBackClick = {
                navController.navigate(Route.AuthRoute.route)
            },
            onRegisterClick = {
                navController.navigate(Route.RegisterRoute.route)
            },
            onForgotClick = {
                navController.navigate(Route.VerifyRoute.route)
            })
    }

}