package com.droid.githubuserdetails.home.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.droid.ffdpboss.home.navigation.HomeScreen
import com.droid.ffdpboss.screen.DetailsScreen
import com.droid.githubuserdetails.screen.HomeScreenPage

@Composable
fun HomeNavigation(
    navController: NavHostController
) {
    NavHost(
        modifier = Modifier.fillMaxSize(),
        navController = navController,
        startDestination = HomeScreen.Home.route
    ) {
        composable(HomeScreen.Home.route) {
            //SearchResultScreen(navController=navController)
            HomeScreenPage(navController)
        }
        composable(
            route = HomeScreen.Details.route+"/{login}/{id}/{avatar_url}/{type}/{score}",
            arguments = listOf(
                navArgument("login") { type = NavType.StringType },
                navArgument("id") { type = NavType.LongType },
                navArgument("avatar_url") { type = NavType.StringType },
                navArgument("type") { type = NavType.StringType },
                navArgument("score") { type = NavType.FloatType } // Navigation uses Float for decimals
            )
        ) { backStackEntry ->
            // Pass it to your screen
            DetailsScreen(navController)
        }
    }
}