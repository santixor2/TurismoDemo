package com.turismolgsm.app.feature.home.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.turismolgsm.app.R

@Composable
fun EventList(
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(bottom = 16.dp)
    ) {
        item {
            EventItem(
                imageRes = R.drawable.ic_app,
                title = "Feria Gastronómica",
                date = "Sáb 14 Dic",
                time = "12:00 - 22:00",
                location = "Plaza Central"
            )
        }
        item {
            EventItem(
                imageRes = R.drawable.ic_app,
                title = "Festival de Música",
                date = "Sáb 14 Dic",
                time = "12:00 - 22:00",
                location = "Plaza Central"
            )
        }
        item {
            EventItem(
                imageRes = R.drawable.ic_app,
                title = "Festival de Música",
                date = "Sáb 14 Dic",
                time = "12:00 - 22:00",
                location = "Plaza Central"
            )
        }
        item {
            EventItem(
                imageRes = R.drawable.ic_app,
                title = "Festival de Música",
                date = "Sáb 14 Dic",
                time = "12:00 - 22:00",
                location = "Plaza Central"
            )
        }
        item {
            EventItem(
                imageRes = R.drawable.ic_app,
                title = "Festival de Música",
                date = "Sáb 14 Dic",
                time = "12:00 - 22:00",
                location = "Plaza Central"
            )
        }
        item {
            EventItem(
                imageRes = R.drawable.ic_app,
                title = "Festival de Música",
                date = "Sáb 14 Dic",
                time = "12:00 - 22:00",
                location = "Plaza Central"
            )
        }
        item {
            EventItem(
                imageRes = R.drawable.ic_app,
                title = "Festival de Música",
                date = "Sáb 14 Dic",
                time = "12:00 - 22:00",
                location = "Plaza Central"
            )
        }
        item {
            EventItem(
                imageRes = R.drawable.ic_app,
                title = "Festival de Música",
                date = "Sáb 14 Dic",
                time = "12:00 - 22:00",
                location = "Plaza Central"
            )
        }
        item {
            EventItem(
                imageRes = R.drawable.ic_app,
                title = "Festival de Música",
                date = "Sáb 14 Dic",
                time = "12:00 - 22:00",
                location = "Plaza Central"
            )
        }
        item {
            EventItem(
                imageRes = R.drawable.ic_app,
                title = "Festival de Música",
                date = "Sáb 14 Dic",
                time = "12:00 - 22:00",
                location = "Plaza Central"
            )
        }
    }
}
