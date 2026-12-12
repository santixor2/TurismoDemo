package com.turismolgsm.app.feature.maps.presentation.content

import androidx.annotation.DrawableRes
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
import com.turismolgsm.app.feature.maps.presentation.viewmodel.FoodPlace
import com.turismolgsm.app.feature.maps.presentation.viewmodel.HotelPlace

private data class PlaceDetailUiData(
    val name: String,
    val categoryLabel: String,
    val fullDescription: String,
    val latitude: Double,
    val longitude: Double,
    val address: String,
    val schedule: String,
    val rating: Float,
    val highlightLabel: String,
    val highlightBadge: String,
    val secondaryLabel: String,
    val secondaryValue: String,
    val listTitle: String,
    val listItems: List<String>
)

private fun FoodPlace.toDetailUiData(): PlaceDetailUiData = PlaceDetailUiData(
    name = name,
    categoryLabel = categoryLabel,
    fullDescription = fullDescription,
    latitude = latitude,
    longitude = longitude,
    address = address,
    schedule = schedule,
    rating = rating,
    highlightLabel = "Rango de precios:",
    highlightBadge = priceRange,
    secondaryLabel = "Reserva:",
    secondaryValue = if (requiresReservation) "Requiere reserva" else "Sin reserva",
    listTitle = "Especialidades:",
    listItems = specialtyDishes
)

private fun HotelPlace.toDetailUiData(): PlaceDetailUiData = PlaceDetailUiData(
    name = name,
    categoryLabel = categoryLabel,
    fullDescription = fullDescription,
    latitude = latitude,
    longitude = longitude,
    address = address,
    schedule = schedule,
    rating = rating,
    highlightLabel = "Precio por noche:",
    highlightBadge = pricePerNight,
    secondaryLabel = "Horarios:",
    secondaryValue = checkInOut,
    listTitle = "Servicios:",
    listItems = amenities
)

@Composable
fun PlaceDetailContent(
    modifier: Modifier = Modifier,
    foodPlace: FoodPlace? = FoodPlace.all.first(),
    hotelPlace: HotelPlace? = null,
    @DrawableRes imageRes: Int? = null,
    onHowToGetThereClick: (latitude: Double, longitude: Double) -> Unit = { _, _ -> }
) {
    val detailData = when {
        hotelPlace != null -> hotelPlace.toDetailUiData()
        foodPlace != null -> foodPlace.toDetailUiData()
        else -> return
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC))
    ) {
        PlaceDetailTopBar()

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
        ) {
            PlaceDetailHeader(
                categoryLabel = detailData.categoryLabel,
                name = detailData.name,
                rating = detailData.rating,
                schedule = detailData.schedule,
                address = detailData.address,
                imageRes = imageRes
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 20.dp)
            ) {
                Text(
                    text = detailData.fullDescription,
                    fontSize = 15.sp,
                    lineHeight = 23.sp,
                    color = Color(0xFF475569)
                )

                Spacer(modifier = Modifier.height(20.dp))

                PlaceDetailInfoCard(
                    highlightLabel = detailData.highlightLabel,
                    highlightBadge = detailData.highlightBadge,
                    secondaryLabel = detailData.secondaryLabel,
                    secondaryValue = detailData.secondaryValue,
                    listTitle = detailData.listTitle,
                    listItems = detailData.listItems
                )
            }
        }

        PlaceDetailBottomBar(
            onHowToGetThereClick = {
                onHowToGetThereClick(detailData.latitude, detailData.longitude)
            }
        )
    }
}

@Preview(showBackground = true, name = "Food Place Detail")
@Composable
private fun PlaceDetailFoodPreview() {
    TurismolgsmTheme(darkTheme = false) {
        PlaceDetailContent(foodPlace = FoodPlace.all.first())
    }
}

@Preview(showBackground = true, name = "Hotel Place Detail")
@Composable
private fun PlaceDetailHotelPreview() {
    TurismolgsmTheme(darkTheme = false) {
        PlaceDetailContent(hotelPlace = HotelPlace.all.first())
    }
}
