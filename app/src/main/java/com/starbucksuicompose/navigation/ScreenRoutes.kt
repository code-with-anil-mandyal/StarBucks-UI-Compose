package com.starbucksuicompose.navigation

sealed class ScreenRoutes(val route: String) {
    object SplashScreen : ScreenRoutes("splash_screen")
    object ProductDetailsScreen : ScreenRoutes("product_details_screen")
    object HomeScreen : ScreenRoutes("home_screen")

}