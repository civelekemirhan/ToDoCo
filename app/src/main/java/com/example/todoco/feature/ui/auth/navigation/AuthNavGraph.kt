package com.example.todoco.feature.ui.auth.navigation


import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.todoco.common.util.Constants
import com.example.todoco.common.util.Constants.AUTH_GRAPH_ROUTE
import com.example.todoco.common.util.Constants.LOGIN_SCREEN_ROUTE
import com.example.todoco.common.util.Constants.REGISTER_SCREEN_ROUTE
import com.example.todoco.feature.ui.auth.login.LoginScreen
import com.example.todoco.feature.ui.auth.register.RegisterScreen

fun NavGraphBuilder.authNavGraph(navController: NavHostController){

    navigation(startDestination = LOGIN_SCREEN_ROUTE, route = AUTH_GRAPH_ROUTE) {
        composable(route = LOGIN_SCREEN_ROUTE) {
            LoginScreen(
                onNavigateToHome = {
                    navController.navigate(Constants.MAIN_GRAPH_ROUTE){
                        popUpTo(LOGIN_SCREEN_ROUTE){
                            inclusive = true
                        }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(REGISTER_SCREEN_ROUTE)
                }
            )
        }
        composable(route = REGISTER_SCREEN_ROUTE) {
          RegisterScreen(
              onNavigateToLogin = {
                  navController.navigate(LOGIN_SCREEN_ROUTE){
                      popUpTo(REGISTER_SCREEN_ROUTE){
                          inclusive = true
                      }
                  }
              }
          )
        }
    }
}