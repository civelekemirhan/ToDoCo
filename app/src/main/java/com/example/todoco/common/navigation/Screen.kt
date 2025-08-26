package com.example.todoco.common.navigation

import com.example.todoco.common.util.Constants.ADD_TODO_SCREEN_ROUTE
import com.example.todoco.common.util.Constants.GROUP_CONTENT_SCREEN_ROUTE
import com.example.todoco.common.util.Constants.HOME_SCREEN_ROUTE
import com.example.todoco.common.util.Constants.LOGIN_SCREEN_ROUTE
import com.example.todoco.common.util.Constants.ONBOARDING_SCREEN_ROUTE
import com.example.todoco.common.util.Constants.PROFILE_SCREEN_ROUTE
import com.example.todoco.common.util.Constants.REGISTER_SCREEN_ROUTE
import com.example.todoco.common.util.Constants.SPLASH_SCREEN_ROUTE

sealed class Screen(val route: String) {

    data object Splash:Screen(SPLASH_SCREEN_ROUTE);
    data object OnBoarding:Screen(ONBOARDING_SCREEN_ROUTE);
    data object Register:Screen(REGISTER_SCREEN_ROUTE);
    data object Login:Screen(LOGIN_SCREEN_ROUTE);
    data object Home:Screen(HOME_SCREEN_ROUTE);
    data object Profile:Screen(PROFILE_SCREEN_ROUTE);
    data object GroupContent:Screen(GROUP_CONTENT_SCREEN_ROUTE);
    data object AddTodo:Screen(ADD_TODO_SCREEN_ROUTE);


}