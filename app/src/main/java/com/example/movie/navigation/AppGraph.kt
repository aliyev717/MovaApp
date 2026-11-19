package com.example.movie.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.movie.screen.auth.authNavigation
import com.example.movie.screen.home.homeNavigation
import com.example.movie.screen.login.loginNavigation
import com.example.movie.screen.onboard.onBoardNavigation
import com.example.movie.screen.profile.profileNavigation
import com.example.movie.screen.register.registerNavigation
import com.example.movie.screen.reset_password.resetNavigation
import com.example.movie.screen.splash.splashNavigation
import com.example.movie.screen.verification.verifyNavigation

@Composable
fun AppGraph() {

    val navController = rememberNavController()

    Scaffold() { contentPadding ->
        NavHost(
            navController = navController,
            startDestination = Route.SplashRoute.route,
            modifier = Modifier.padding(contentPadding)
        ) {
            homeNavigation(navController)
            registerNavigation(navController)
            loginNavigation(navController)
            splashNavigation(navController)
            onBoardNavigation(navController)
            authNavigation(navController)
            verifyNavigation(navController)
            resetNavigation(navController)
            profileNavigation(navController)
        }
    }
}

