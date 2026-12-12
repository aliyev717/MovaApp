package com.example.movie.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.movie.common.AppBottomNavBar
import com.example.movie.common.bottomNavItems
import com.example.movie.component.BackTopBar
import com.example.movie.component.CustomTopBar
import com.example.movie.screen.actors.actorNavigation
import com.example.movie.screen.comment.commentNavigation
import com.example.movie.screen.detail.detailNavigation
import com.example.movie.screen.explore.exploreNavigation
import com.example.movie.screen.home.homeNavigation
import com.example.movie.screen.login.loginNavigation
import com.example.movie.screen.mylist.myListNavigation
import com.example.movie.screen.notification.notificationNavigation
import com.example.movie.screen.profile.profileNavigation
import com.example.movie.screen.register.registerNavigation
import com.example.movie.screen.see_all.seeAllNavigation
import com.example.movie.screen.splash.splashNavigation

@Composable
fun AppGraph() {

    val navController = rememberNavController()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val bottomBarRoutes = listOf(
        Route.HomeRoute.route,
        Route.ExploreRoute.route,
        Route.MyListRoute.route
    )
    val showBottomBar = currentRoute in bottomBarRoutes

    val selectedIndex = when (currentRoute) {
        Route.ExploreRoute.route -> 1
        //else -> 0
        Route.HomeRoute.route -> 0
        else -> 2
    }

    Scaffold(
        topBar = {
            when (currentRoute) {
                Route.HomeRoute.route -> CustomTopBar(
                    text = "Home",
                    onNotificationClick = {
                        navController.navigate(Route.NotificationRoute.route)
                    }
                )

                Route.ExploreRoute.route -> CustomTopBar(
                    text = "Explore",
                    onNotificationClick = {
                        navController.navigate(Route.NotificationRoute.route)
                    }
                )

                Route.SeeAllRoute.route -> BackTopBar(
                    text = "Movie Details",
                    onClick = { navController.popBackStack() }
                )

                Route.NotificationRoute.route -> BackTopBar(
                    text = "Notifications",
                    onClick = { navController.popBackStack() }
                )
                Route.DetailRoute.route -> BackTopBar(
                    text = "Movie Details",
                    onClick = { navController.popBackStack() }
                )

                Route.MyListRoute.route -> CustomTopBar(
                    text = "Explore",
                    onNotificationClick = {
                        navController.navigate(Route.NotificationRoute.route)
                    }
                )

                Route.ActorRoute.route -> BackTopBar(
                    text = "Movie Details",
                    onClick = { navController.popBackStack() }
                )
            }
        },
        bottomBar = {
            if (showBottomBar) {
                AppBottomNavBar(
                    items = bottomNavItems,
                    selectedIndex = selectedIndex,
                    onItemClick = { index ->
                        when (index) {
                            0 -> navController.navigate(Route.HomeRoute.route) {
                                popUpTo(Route.HomeRoute.route)
                                launchSingleTop = true
                            }

                            1 -> navController.navigate(Route.ExploreRoute.route) {
                                popUpTo(Route.ExploreRoute.route)
                                launchSingleTop = true
                            }

                            2 -> navController.navigate(Route.MyListRoute.route) {
                                popUpTo(Route.MyListRoute.route)
                                launchSingleTop = true
                            }
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Route.HomeRoute.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            registerNavigation(navController)
            splashNavigation(navController)
            homeNavigation(navController)
            loginNavigation(navController)
            seeAllNavigation(navController)
            profileNavigation(navController)
            exploreNavigation(navController)
            notificationNavigation(navController)
            detailNavigation(navController)
            actorNavigation(navController)
            commentNavigation(navController)
            myListNavigation(navController)
        }
    }
}


