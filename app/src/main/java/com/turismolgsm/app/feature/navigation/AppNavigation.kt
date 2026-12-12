package com.turismolgsm.app.feature.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.turismolgsm.app.feature.home.presentation.navigation.homeGraph
import com.turismolgsm.app.feature.maps.presentation.navigation.mapGraph
import com.turismolgsm.app.feature.telephone.presentation.navigation.telephoneGraph

@Composable
fun AppNavigation(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = HomeRoute,
        modifier = modifier
    ) {
        homeGraph(navController = navController)
        mapGraph(navController = navController)
        telephoneGraph(navController = navController)
    }
}
