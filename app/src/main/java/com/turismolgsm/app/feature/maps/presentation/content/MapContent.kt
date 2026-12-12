package com.turismolgsm.app.feature.maps.presentation.content

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.turismolgsm.app.feature.maps.presentation.components.CapitalMapExample
import com.turismolgsm.app.feature.maps.presentation.components.MapTab
import com.turismolgsm.app.feature.maps.presentation.components.MapsTabRow
import com.turismolgsm.app.feature.maps.presentation.viewmodel.MapUiState

@Composable
fun MapContent(
    uiState: MapUiState,
) {
    var selectedTab by rememberSaveable { mutableStateOf(MapTab.MAP) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        MapsTabRow(
            tabs = MapTab.entries,
            selectedTab = selectedTab,
            onTabSelected = { selectedTab = it }
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
        ) {
            when (selectedTab) {
                MapTab.MAP -> {
                    CapitalMapExample(uiState = uiState)
                }

                MapTab.GUIDE -> {
                    Text(
                        text = "GUIAS",
                        fontSize = 16.sp,
                        lineHeight = 24.sp,
                        letterSpacing = 0.sp,
                        fontWeight = FontWeight.W600,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

    }
}