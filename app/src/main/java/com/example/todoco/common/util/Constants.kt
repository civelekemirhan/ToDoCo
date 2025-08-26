package com.example.todoco.common.util

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp


object Constants {

    // Welcome Routes
    const val SPLASH_SCREEN_ROUTE = "splash_navigation"
    const val ONBOARDING_SCREEN_ROUTE = "onboarding_navigation"

    const val SPLASH_GRAPH_ROUTE = "splash_graph"

    // Auth Routes
    const val REGISTER_SCREEN_ROUTE = "register_navigation"
    const val LOGIN_SCREEN_ROUTE = "login_navigation"

    const val AUTH_GRAPH_ROUTE = "auth_graph"

    // Home Routes
    const val MAIN_SCREEN_ROUTE = "main_navigation"
    const val HOME_SCREEN_ROUTE = "home_navigation"
    const val PROFILE_SCREEN_ROUTE = "profile_navigation"
    const val GROUP_CONTENT_SCREEN_ROUTE = "group_content_navigation"
    const val ADD_TODO_SCREEN_ROUTE = "add_todo_navigation"

    const val MAIN_GRAPH_ROUTE = "main_graph"


    //SCREEN CONFIGURATION
    val configuration
        @Composable
        get() = LocalConfiguration.current
    val screenWidth
        @Composable
        get() = configuration.screenWidthDp.dp
    val screenHeight
        @Composable
        get() = configuration.screenHeightDp.dp


}