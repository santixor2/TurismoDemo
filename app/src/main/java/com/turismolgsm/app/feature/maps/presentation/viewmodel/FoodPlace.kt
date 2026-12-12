package com.turismolgsm.app.feature.maps.presentation.viewmodel

sealed class FoodPlace(
    val id: String,
    val name: String,
    val categoryLabel: String,
    val shortDescription: String,
    val fullDescription: String,
    val latitude: Double,
    val longitude: Double,
    val address: String,
    val schedule: String,
    val rating: Float,
    val priceRange: String,
    val specialtyDishes: List<String>,
    val requiresReservation: Boolean = false
) {
    data object LaCasona : FoodPlace(
        id = "food_1",
        name = "La Casona Regional",
        categoryLabel = "Restaurante",
        shortDescription = "Platos típicos del norte, empanadas y cocina casera.",
        fullDescription = "Restaurante tradicional con patio arbolado especializado en recetas regionales elaboradas con ingredientes locales.",
        latitude = -34.5037, // Completar a mano
        longitude = -58.4816, // Completar a mano
        address = "Av. San Martín 420",
        schedule = "Mar a Dom · 12:00 - 15:30 y 20:00 - 00:00",
        rating = 4.8f,
        priceRange = "$$",
        specialtyDishes = listOf(
            "Empanadas cortadas a cuchillo",
            "Humita en chala",
            "Locro tradicional"
        ),
        requiresReservation = false
    )

    data object CafeDelPaseo : FoodPlace(
        id = "food_2",
        name = "Café del Paseo",
        categoryLabel = "Cafetería",
        shortDescription = "Café de especialidad, pastelería artesanal y meriendas.",
        fullDescription = "Cafetería frente a la plaza principal ideal para desayunos, meriendas con productos regionales y pausas durante el recorrido.",
        latitude = -34.6837, // Completar a mano
        longitude = -58.8816, // Completar a mano
        address = "Belgrano 185",
        schedule = "Lun a Dom · 07:30 - 21:00",
        rating = 4.7f,
        priceRange = "$",
        specialtyDishes = listOf(
            "Café filtrado de altura",
            "Medialunas de manteca",
            "Torta de nuez y dulce de leche"
        ),
        requiresReservation = false
    )

    data object ElFogonCriollo : FoodPlace(
        id = "food_3",
        name = "El Fogón Criollo",
        categoryLabel = "Parrilla",
        shortDescription = "Cortes a las brasas, achuras y vinos regionales.",
        fullDescription = "Parrilla tradicional a leña con selección de cortes vacunos, guarniciones caseras y opciones para compartir en familia.",
        latitude = -34.1037, // Completar a mano
        longitude = -58.6816, // Completar a mano
        address = "Av. Libertad 890",
        schedule = "Mié a Dom · 12:30 - 16:00 y 20:30 - 00:30",
        rating = 4.9f,
        priceRange = "$$$",
        specialtyDishes = listOf(
            "Asado de tira a la estaca",
            "Bife de chorizo",
            "Provoleta con hierbas"
        ),
        requiresReservation = true
    )

    companion object {
        val all: List<FoodPlace> = listOf(LaCasona, CafeDelPaseo, ElFogonCriollo)
    }
}
