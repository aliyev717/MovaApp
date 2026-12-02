package com.example.movie.navigation

sealed class Route(val route: String) {

    data object SplashRoute : Route("splashRoute")

    data object OnBoardRoute : Route("onBoardRoute")

    data object AuthRoute : Route("authRoute")

    data object LoginRoute : Route("loginRoute")

    data object RegisterRoute : Route("registerRoute")

    data object HomeRoute : Route("homeRoute")

    data object VerifyRoute : Route("verifyRoute")

    data object ResetRoute : Route("resetRoute")

    data object ProfileRoute : Route("profileRoute")

    data object DetailRoute : Route("detailRoute/{section}") {
        fun createRoute(section: String) = "detailRoute/$section"
    }

    data object ExploreRoute : Route("exploreRoute")
    data object NotificationRoute : Route("notificationRoute")

}