package com.turismolgsm.app.feature.maps.presentation.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MapViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(MapUiState())
    val uiState: StateFlow<MapUiState> = _uiState.asStateFlow()

    fun selectFilter(filter: MapFilter) {
        _uiState.update { current ->
            current.copy(
                selectedFilter = filter,
                selectedFoodPlace = null,
                selectedHotelPlace = null
            )
        }
    }

    fun selectFoodPlace(place: FoodPlace) {
        _uiState.update { current ->
            current.copy(
                selectedFoodPlace = place,
                selectedHotelPlace = null
            )
        }
    }

    fun selectHotelPlace(place: HotelPlace) {
        _uiState.update { current ->
            current.copy(
                selectedHotelPlace = place,
                selectedFoodPlace = null
            )
        }
    }

    fun clearSelection() {
        _uiState.update { current ->
            current.copy(
                selectedFoodPlace = null,
                selectedHotelPlace = null
            )
        }
    }

    fun getFoodPlaceById(id: String): FoodPlace? {
        return _uiState.value.foodPlaces.find { it.id == id }
    }

    fun getHotelPlaceById(id: String): HotelPlace? {
        return _uiState.value.hotelPlaces.find { it.id == id }
    }
}
