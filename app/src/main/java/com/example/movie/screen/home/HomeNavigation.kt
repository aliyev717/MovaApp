package com.example.movie.screen.home

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.movie.navigation.Route

fun NavGraphBuilder.homeNavigation(navController: NavController) {
    composable(route = Route.HomeRoute.route) {
        HomeScreen()
    }
}