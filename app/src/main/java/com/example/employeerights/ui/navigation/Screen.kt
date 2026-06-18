package com.example.employeerights.ui.navigation
sealed class Screen(val route: String) {

    object Splash : Screen("splash")

    object Home : Screen("home")

    object Details : Screen("details")

    object Leaves : Screen("leaves")

    object Resignation : Screen("resignation")

    object Calculator : Screen("calculator")
}