package com.turismolgsm.app.feature.maps.presentation.viewmodel

sealed class HotelPlace(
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
    val pricePerNight: String,
    val checkInOut: String,
    val amenities: List<String>
) {
    data object PortalDeLasYungas : HotelPlace(
        id = "hotel_1",
        name = "Hotel Portal de las Yungas",
        categoryLabel = "Hotel",
        shortDescription = "Habitaciones climatizadas en el centro con desayuno regional.",
        fullDescription = "Hotel céntrico con atención personalizada, habitaciones confortables con aire acondicionado, patio interno y asesoramiento turístico para excursiones.",
        latitude = 0.0, // Completar a mano
        longitude = 0.0, // Completar a mano
        address = "Av. San Martín 540",
        schedule = "Recepción 24 h",
        rating = 4.7f,
        pricePerNight = "$$",
        checkInOut = "Check-in 14:00 · Check-out 10:00",
        amenities = listOf(
            "Desayuno regional incluido",
            "Wi-Fi gratuito",
            "Aire acondicionado",
            "Cochera cubierta"
        )
    )

    data object HosteriaSelvaYCerros : HotelPlace(
        id = "hotel_2",
        name = "Hostería Selva y Cerros",
        categoryLabel = "Hostería",
        shortDescription = "Entorno natural tranquilo con piscina y vista a las sierras.",
        fullDescription = "Hostería rodeada de vegetación autóctona ideal para descansar después de recorrer los senderos, con amplios jardines y piscina al aire libre.",
        latitude = 0.0, // Completar a mano
        longitude = 0.0, // Completar a mano
        address = "Calle Belgrano 920",
        schedule = "Recepción 07:00 - 23:00",
        rating = 4.8f,
        pricePerNight = "$$$",
        checkInOut = "Check-in 13:00 · Check-out 10:30",
        amenities = listOf(
            "Piscina al aire libre",
            "Desayuno incluido",
            "Estacionamiento privado",
            "Parque y quincho"
        )
    )

    data object CabanasDelValle : HotelPlace(
        id = "hotel_3",
        name = "Cabañas del Valle",
        categoryLabel = "Cabañas",
        shortDescription = "Cabañas equipadas para familias y grupos con parrilla propia.",
        fullDescription = "Complejo de cabañas independientes totalmente equipadas con cocina, espacio verde y parrilla individual, pensado para estadías cómodas en grupo o familia.",
        latitude = 0.0, // Completar a mano
        longitude = 0.0, // Completar a mano
        address = "Ruta Nacional 34, Km 1285",
        schedule = "Recepción 08:00 - 22:00",
        rating = 4.6f,
        pricePerNight = "$$",
        checkInOut = "Check-in 14:00 · Check-out 10:00",
        amenities = listOf(
            "Cocina equipada",
            "Parrilla individual",
            "Wi-Fi gratuito",
            "Estacionamiento junto a la cabaña"
        )
    )

    companion object {
        val all: List<HotelPlace> = listOf(
            PortalDeLasYungas,
            HosteriaSelvaYCerros,
            CabanasDelValle
        )
    }
}
