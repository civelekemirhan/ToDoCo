package com.example.todoco.common.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.example.todoco.common.util.Constants.SPLASH_GRAPH_ROUTE
import com.example.todoco.feature.ui.auth.navigation.authNavGraph
import com.example.todoco.feature.ui.main.navigation.mainNavGraph
import com.example.todoco.feature.ui.splash.navigation.splashNavGraph

@Composable
fun SetupNavigation(navController: NavHostController){

    NavHost(
        navController = navController,
        startDestination = SPLASH_GRAPH_ROUTE,
    ) {

            splashNavGraph(navController)

            authNavGraph(navController)

            mainNavGraph(navController)


    }

}