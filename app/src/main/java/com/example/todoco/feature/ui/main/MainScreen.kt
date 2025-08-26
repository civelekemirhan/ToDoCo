package com.example.todoco.feature.ui.main

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.todoco.common.util.Constants.ADD_TODO_SCREEN_ROUTE
import com.example.todoco.common.util.Constants.HOME_SCREEN_ROUTE
import com.example.todoco.common.util.Constants.PROFILE_SCREEN_ROUTE
import com.example.todoco.feature.ui.main.addTodo.AddToDoScreen
import com.example.todoco.feature.ui.main.home.HomeScreen
import com.example.todoco.feature.ui.main.profile.ProfileScreen
import com.google.accompanist.systemuicontroller.rememberSystemUiController

@Composable
fun MainScreen(
    onNavigateToLogin: () -> Unit
) {
    val bottomNavController = rememberNavController()
    val systemUiController = rememberSystemUiController()

    Scaffold(
        bottomBar = {
            BottomBar(navController = bottomNavController)
        }
    ) { innerPadding ->
        NavHost(
            navController = bottomNavController,
            startDestination = HOME_SCREEN_ROUTE,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = HOME_SCREEN_ROUTE) { HomeScreen() }
            composable(route = ADD_TODO_SCREEN_ROUTE) { AddToDoScreen(innerPadding) }
            composable(route = PROFILE_SCREEN_ROUTE) { ProfileScreen(onNavigateToLogin = {
                onNavigateToLogin()
            }) }
        }
    }
}

@Composable
fun BottomBar(navController: NavHostController) {
    val items = listOf(
        BottomNavItem("Home", HOME_SCREEN_ROUTE, Icons.Default.Home, Icons.Outlined.Home),
        BottomNavItem("Add", ADD_TODO_SCREEN_ROUTE, Icons.Default.Add, Icons.Outlined.Add),
        BottomNavItem("Profile", PROFILE_SCREEN_ROUTE, Icons.Default.Person, Icons.Outlined.Person)
    )

    NavigationBar(
        containerColor = Color.White,
        tonalElevation = 4.dp,
        modifier = Modifier
            .shadow(elevation = 16.dp, spotColor = Color.Black, ambientColor = Color.Black)
            .drawBehind {
                val strokeWidth = 2.dp.toPx()
                drawLine(
                    color = Color.Black,
                    start = androidx.compose.ui.geometry.Offset(0f, 0f),
                    end = androidx.compose.ui.geometry.Offset(size.width, 0f),
                    strokeWidth = strokeWidth
                )
            }
    ) {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route

        items.forEach { item ->
            val isSelected = currentRoute == item.route

            NavigationBarItem(
                icon = {
                    Icon(
                        imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                        contentDescription = item.label
                    )
                },
                label = { Text(item.label) },
                selected = isSelected,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(item.route) { inclusive = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                alwaysShowLabel = true,
                colors = androidx.compose.material3.NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.Black,
                    unselectedIconColor = Color.Black.copy(alpha = 0.6f),
                    selectedTextColor = Color.Black,
                    unselectedTextColor = Color.Black.copy(alpha = 0.6f),
                    indicatorColor = Color.Black.copy(alpha = 0.1f)
                )
            )
        }
    }
}



data class BottomNavItem(
    val label: String,
    val route: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)
