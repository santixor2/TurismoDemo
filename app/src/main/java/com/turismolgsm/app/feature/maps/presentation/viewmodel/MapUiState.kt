package com.turismolgsm.app.feature.maps.presentation.viewmodel

enum class MapFilter {
    TODOS,
    COMIDA,
    HOTELES
}

data class MapUiState(
    val foodPlaces: List<FoodPlace> = FoodPlace.all,
    val hotelPlaces: List<HotelPlace> = HotelPlace.all,
    val selectedFilter: MapFilter = MapFilter.TODOS,
    val selectedFoodPlace: FoodPlace? = null,
    val selectedHotelPlace: HotelPlace? = null
) {
    val visibleFoodPlaces: List<FoodPlace>
        get() = if (selectedFilter == MapFilter.TODOS || selectedFilter == MapFilter.COMIDA) {
            foodPlaces
        } else {
            emptyList()
        }

    val visibleHotelPlaces: List<HotelPlace>
        get() = if (selectedFilter == MapFilter.TODOS || selectedFilter == MapFilter.HOTELES) {
            hotelPlaces
        } else {
            emptyList()
        }
}
