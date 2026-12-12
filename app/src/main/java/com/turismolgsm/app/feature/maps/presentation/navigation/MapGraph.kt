package com.turismolgsm.app.feature.maps.presentation.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.turismolgsm.app.feature.maps.presentation.screen.MapScreen
import com.turismolgsm.app.feature.navigation.MapRoute

fun NavGraphBuilder.mapGraph(
    navController: NavHostController
) {
    composable<MapRoute> {
        MapScreen(navController = navController)
    }
}
