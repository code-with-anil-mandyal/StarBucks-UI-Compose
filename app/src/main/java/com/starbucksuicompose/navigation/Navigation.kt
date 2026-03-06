package com.starbucksuicompose.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

import androidx.navigation.compose.rememberNavController
import com.starbucksuicompose.screens.HomeScreen
import com.starbucksuicompose.screens.ProductDetailsScreen
import com.starbucksuicompose.screens.SplashScreen


@Composable
fun Navigation(modifier: Modifier = Modifier){

    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = ScreenRoutes.SplashScreen.route, modifier = modifier){
        composable(ScreenRoutes.SplashScreen.route) {
            SplashScreen(navController)
        }

        composable(ScreenRoutes.HomeScreen.route) {
            HomeScreen(navController)
        }

        composable(ScreenRoutes.ProductDetailsScreen.route) {
            ProductDetailsScreen(navController)
        }
    }
}