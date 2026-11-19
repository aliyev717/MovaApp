package com.example.movie.screen.verification

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.movie.navigation.Route

fun NavGraphBuilder.verifyNavigation(navController: NavController) {
    composable(route = Route.VerifyRoute.route) {

        val viewModel: VerifyViewModel = hiltViewModel()

        val state by viewModel.uiState.collectAsState()

        LaunchedEffect(Unit) {
            viewModel.effect.collect { effect ->
                when (effect) {
                    VerifyEffect.NavigateToResetPassword -> {
                        navController.navigate(Route.ResetRoute.route) {
                            popUpTo(Route.VerifyRoute.route) {
                                inclusive = true
                            }
                        }
                    }
                }
            }
        }

        VerificationScreen(viewModel::onEvent, onBackClick = { navController.popBackStack() })
    }
}
