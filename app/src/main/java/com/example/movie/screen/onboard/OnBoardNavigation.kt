package com.example.movie.screen.onboard

import androidx.compose.runtime.LaunchedEffect
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.movie.navigation.Route

fun NavGraphBuilder.onBoardNavigation(navController: NavController) {
    composable(route = Route.OnBoardRoute.route) {

        val viewModel: OnBoardViewModel = hiltViewModel()

        LaunchedEffect(Unit) {
            viewModel.effect.collect { effect ->
                when (effect) {
                    OnBoardEffect.NavigateToLogin -> {
                        navController.navigate(Route.AuthRoute.route) {
                            popUpTo(Route.OnBoardRoute.route) {
                                inclusive = true
                            }
                        }
                    }
                }
            }
        }

        OnBoardScreen(viewModel::onEvent)
    }

}