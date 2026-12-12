package com.turismolgsm.app.feature.maps.presentation.screen

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import com.turismolgsm.app.feature.maps.presentation.content.MapContent
import com.turismolgsm.app.feature.maps.presentation.viewmodel.MapViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun MapScreen(
    navController: NavHostController,
    viewModel: MapViewModel = koinViewModel()
){
    val state by viewModel.uiState.collectAsState()
    MapContent(uiState = state)
}