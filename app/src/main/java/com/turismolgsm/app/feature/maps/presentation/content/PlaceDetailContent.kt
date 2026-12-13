package com.turismolgsm.app.feature.maps.presentation.content

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.turismolgsm.app.core.ui.theme.TurismolgsmTheme
import com.turismolgsm.app.feature.maps.presentation.components.PlaceDetailBottomBar
import com.turismolgsm.app.feature.maps.presentation.components.PlaceDetailHeader
import com.turismolgsm.app.feature.maps.presentation.components.PlaceDetailInfoCard
import com.turismolgsm.app.feature.maps.presentation.components.PlaceDetailTopBar

@Composable
fun PlaceDetailContent(
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit = {},
    onHowToGetThereClick: () -> Unit = {},
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC)),
    ) {
        PlaceDetailTopBar(
            title = "Detalle del Lugar",
            onBackClick = onBackClick,
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()),
        ) {
            PlaceDetailHeader(
                categoryLabel = "Restaurante",
                name = "La Casona Regional",
                rating = 2.5f,
                schedule = "Mar a Dom · 12:00 - 15:30 y 20:00 - 00:00",
                address = "Av. San Martín 420",
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 20.dp),
            ) {
                Text(
                    text = "Restaurante tradicional con patio arbolado especializado en recetas regionales elaboradas con ingredientes locales.",
                    fontSize = 15.sp,
                    lineHeight = 23.sp,
                    color = Color(0xFF475569),
                )

                Spacer(modifier = Modifier.height(20.dp))

                PlaceDetailInfoCard(
                    highlightLabel = "Rango de precios:",
                    highlightBadge = "$$",
                    secondaryLabel = "Reserva:",
                    secondaryValue = "Sin reserva",
                    listTitle = "Especialidades:",
                    listItems = listOf(
                        "Empanadas cortadas a cuchillo",
                        "Humita en chala",
                        "Locro tradicional",
                    ),
                )
            }
        }

        PlaceDetailBottomBar(
            buttonText = "Cómo llegar",
            onHowToGetThereClick = onHowToGetThereClick,
        )
    }
}

@Preview(showBackground = true, name = "Place Detail")
@Composable
private fun PlaceDetailPreview() {
    TurismolgsmTheme(darkTheme = false) {
        PlaceDetailContent()
    }
}
