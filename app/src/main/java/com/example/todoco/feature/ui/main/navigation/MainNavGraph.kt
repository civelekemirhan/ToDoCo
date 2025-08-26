package com.example.todoco.feature.ui.main.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.todoco.common.util.Constants.AUTH_GRAPH_ROUTE
import com.example.todoco.common.util.Constants.MAIN_GRAPH_ROUTE
import com.example.todoco.common.util.Constants.MAIN_SCREEN_ROUTE
import com.example.todoco.feature.ui.main.MainScreen

fun NavGraphBuilder.mainNavGraph(navController: NavHostController) {

    navigation(
        startDestination = MAIN_SCREEN_ROUTE,
        route = MAIN_GRAPH_ROUTE
    ){
        composable(route = MAIN_SCREEN_ROUTE){
            MainScreen(onNavigateToLogin={
                navController.navigate(AUTH_GRAPH_ROUTE){
                    popUpTo(MAIN_GRAPH_ROUTE){inclusive = true}
                }
            })
        }

    }


}