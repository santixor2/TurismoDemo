package com.turismolgsm.app.feature.navigation

import com.turismolgsm.app.R

sealed class BarItem(
    val screen: Any,
    val title: String,
    val icon: Int
) {
    data object Home : BarItem(
        screen = HomeRoute,
        title = "Inicio",
        icon = R.drawable.ic_home
    )

    data object Maps : BarItem(
        screen = MapRoute,
        title = "Explorar",
        icon = R.drawable.ic_explore
    )

    data object Telephone : BarItem(
        screen = TelephoneRoute,
        title = "Telefonos",
        icon = R.drawable.ic_phone
    )
    companion object {
        val items = listOf(Home, Maps, Telephone)
    }
}
