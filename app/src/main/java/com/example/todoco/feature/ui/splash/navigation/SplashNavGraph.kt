package com.example.todoco.feature.ui.splash.navigation

import SplashScreen
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.todoco.common.util.Constants.AUTH_GRAPH_ROUTE
import com.example.todoco.common.util.Constants.MAIN_GRAPH_ROUTE
import com.example.todoco.common.util.Constants.SPLASH_GRAPH_ROUTE
import com.example.todoco.common.util.Constants.SPLASH_SCREEN_ROUTE

fun NavGraphBuilder.splashNavGraph(navController: NavHostController){

    navigation(startDestination = SPLASH_SCREEN_ROUTE, route = SPLASH_GRAPH_ROUTE) {
        composable(route = SPLASH_SCREEN_ROUTE) {
            SplashScreen(
                onNavigateLogin = {
                    navController.navigate(AUTH_GRAPH_ROUTE){
                        popUpTo(SPLASH_SCREEN_ROUTE){
                            inclusive = true
                        }
                    }
                },
                onNavigateHome = {
                    navController.navigate(MAIN_GRAPH_ROUTE){
                        popUpTo(SPLASH_SCREEN_ROUTE){
                            inclusive = true
                        }
                    }
                }
            )
        }
    }
}