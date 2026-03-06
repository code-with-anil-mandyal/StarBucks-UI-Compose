package com.starbucksuicompose.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.starbucksuicompose.components.AppLogo
import com.starbucksuicompose.navigation.ScreenRoutes
import com.starbucksuicompose.ui.theme.Background
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    navHostController: NavHostController,
){
    LaunchedEffect(key1 = Unit) {
        delay(2000)
        navHostController.navigate(ScreenRoutes.HomeScreen.route)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Background),
        contentAlignment = Alignment.Center
    ) {
        AppLogo()
    }
}