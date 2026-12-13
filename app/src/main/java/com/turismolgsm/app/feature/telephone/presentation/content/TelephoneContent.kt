package com.turismolgsm.app.feature.telephone.presentation.content

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.turismolgsm.app.R
import com.turismolgsm.app.core.ui.theme.TurismolgsmTheme
import com.turismolgsm.app.feature.telephone.presentation.components.TelephoneItem
import com.turismolgsm.app.feature.telephone.presentation.components.TelephoneTopBar

@Composable
fun TelephoneContent(
    modifier: Modifier = Modifier,
    onCallClick: (String) -> Unit = {},
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC)),
    ) {
        TelephoneTopBar(
            title = "Teléfonos",
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            contentPadding = PaddingValues(top = 20.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item {
                Text(
                    text = "Teléfonos Útiles / Emergencias",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0F172A),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 4.dp),
                )
            }

            item {
                TelephoneItem(
                    iconRes = R.drawable.ic_hospital,
                    title = "Hospital",
                    onCallClick = { onCallClick("Hospital") },
                )
            }

            item {
                TelephoneItem(
                    iconRes = R.drawable.ic_police,
                    title = "Policía",
                    onCallClick = { onCallClick("Policía") },
                )
            }

            item {
                TelephoneItem(
                    iconRes = R.drawable.ic_civil_defense,
                    title = "Defensa Civil",
                    onCallClick = { onCallClick("Defensa Civil") },
                )
            }

            item {
                TelephoneItem(
                    iconRes = R.drawable.ic_firefighter,
                    title = "Bomberos",
                    onCallClick = { onCallClick("Bomberos") },
                )
            }

            item {
                TelephoneItem(
                    iconRes = R.drawable.ic_auto_repair,
                    title = "Auxilios Mecánicos",
                    onCallClick = { onCallClick("Auxilios Mecánicos") },
                )
            }
        }
    }
}

@Preview(showBackground = true, name = "Telephone Content")
@Composable
private fun TelephoneContentPreview() {
    TurismolgsmTheme(darkTheme = false) {
        TelephoneContent()
    }
}
