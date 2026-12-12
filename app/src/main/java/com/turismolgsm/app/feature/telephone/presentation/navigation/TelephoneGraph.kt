package com.turismolgsm.app.feature.telephone.presentation.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.turismolgsm.app.feature.navigation.TelephoneRoute
import com.turismolgsm.app.feature.telephone.presentation.TelephoneScreen

fun NavGraphBuilder.telephoneGraph(
    navController: NavHostController
) {
    composable<TelephoneRoute> {
        TelephoneScreen(navController = navController)
    }
}
