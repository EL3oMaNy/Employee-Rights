package com.example.employeerights.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.employeerights.ui.screens.calculator.EndOfServiceCalculatorScreen
import com.example.employeerights.ui.screens.details.DetailsScreen
import com.example.employeerights.ui.screens.home.EmployeeRightsHomeScreen
import com.example.employeerights.ui.screens.leaves.LeavesScreen
import com.example.employeerights.ui.screens.resignation.ResignationScreen
import com.example.employeerights.ui.screens.splash.EmployeeRightsSplashScreen

@Composable
fun NavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {

        composable(Screen.Splash.route) {

            EmployeeRightsSplashScreen(
                onTransitionToHome = {

                    navController.navigate(Screen.Home.route) {

                        popUpTo(Screen.Splash.route) {
                            inclusive = true
                        }

                        launchSingleTop = true
                    }
                }
            )
        }

        composable(Screen.Home.route) {

            EmployeeRightsHomeScreen(
                navController = navController,
                onNavigate = { route ->

                    navController.navigate(route) {

                        popUpTo(Screen.Home.route) {
                            saveState = true
                        }

                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }

        composable(Screen.Details.route) {

            DetailsScreen(
                navController = navController
            )
        }

        composable(Screen.Calculator.route) {

            EndOfServiceCalculatorScreen(
                navController = navController
            )
        }

        composable(Screen.Leaves.route) {

            LeavesScreen(
                navController = navController
            )
        }

        composable(Screen.Resignation.route) {

            ResignationScreen(
                navController = navController
            )
        }
    }
}