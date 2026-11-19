package com.example.movie.screen.splash

import androidx.compose.runtime.LaunchedEffect
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.movie.navigation.Route
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

fun NavGraphBuilder.splashNavigation(navController: NavController) {
    composable(route = Route.SplashRoute.route) {

        val viewModel: SplashViewModel = hiltViewModel()

        LaunchedEffect(Unit) {
            delay(3000.milliseconds)
            when (viewModel.goDestination()) {
                SplashDestination.WELCOME -> {
                    navController.navigate(Route.OnBoardRoute.route) {
                        popUpTo(Route.SplashRoute.route) {
                            inclusive = true
                        }
                    }
                }

                SplashDestination.HOME -> {
                    navController.navigate(Route.HomeRoute.route) {
                        popUpTo(Route.SplashRoute.route) {
                            inclusive = true
                        }
                    }
                }

                SplashDestination.LOGIN -> {
                    navController.navigate(Route.AuthRoute.route) {
                        popUpTo(Route.SplashRoute.route) {
                            inclusive = true
                        }
                    }
                }
            }
        }
        SplashScreen()
    }
}
