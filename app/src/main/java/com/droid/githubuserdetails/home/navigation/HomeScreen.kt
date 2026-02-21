package com.droid.ffdpboss.home.navigation

sealed class HomeScreen(val route: String) {

    data object Home : HomeScreen("home_screen")

    data object Details : HomeScreen("details")

    data object Profile : HomeScreen("profile")
}

