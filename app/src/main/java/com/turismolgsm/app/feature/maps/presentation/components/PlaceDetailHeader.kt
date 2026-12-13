package com.turismolgsm.app.feature.maps.presentation.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.turismolgsm.app.R
import java.util.Locale

@Composable
fun PlaceDetailHeader(
    categoryLabel: String,
    name: String,
    rating: Float,
    schedule: String,
    address: String,
    modifier: Modifier = Modifier,
    @DrawableRes imageRes: Int? = null,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        if (imageRes != null) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp),
            )
        } else {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFFE6F4F1),
                                Color(0xFFF1F5F9),
                            ),
                        ),
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_app),
                    contentDescription = name,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.size(110.dp),
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(horizontal = 20.dp, vertical = 18.dp),
        ) {
            PlaceCategoryBadge(text = categoryLabel)

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = name,
                fontSize = 24.sp,
                lineHeight = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0F172A),
            )

            Spacer(modifier = Modifier.height(10.dp))

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
                itemVerticalAlignment = Alignment.CenterVertically,
            ) {
                RatingStarsRow(rating = rating)
                Text(
                    text = schedule,
                    fontSize = 13.sp,
                    lineHeight = 18.sp,
                    color = Color(0xFF475569),
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_map_test),
                    contentDescription = null,
                    tint = Color(0xFF0D9488),
                    modifier = Modifier.size(16.dp),
                )
                Text(
                    text = address,
                    fontSize = 13.sp,
                    lineHeight = 18.sp,
                    color = Color(0xFF475569),
                )
            }
        }
    }
}

@Composable
private fun RatingStarsRow(
    rating: Float,
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
            for (index in 1..5) {
                val fillFraction = (rating - (index - 1)).coerceIn(0f, 1f)
                Box(modifier = Modifier.size(16.dp)) {
                    Icon(
                        imageVector = StarFilledIcon,
                        contentDescription = null,
                        tint = Color(0xFFE2E8F0),
                        modifier = Modifier.matchParentSize(),
                    )
                    if (fillFraction > 0f) {
                        Icon(
                            imageVector = StarFilledIcon,
                            contentDescription = null,
                            tint = Color(0xFFFBBF24),
                            modifier = Modifier
                                .matchParentSize()
                                .drawWithContent {
                                    clipRect(right = size.width * fillFraction) {
                                        this@drawWithContent.drawContent()
                                    }
                                },
                        )
                    }
                }
            }
        }
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = String.format(Locale.US, "%.1f", rating),
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0F172A),
        )
    }
}

@Composable
fun PlaceCategoryBadge(
    text: String,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = Color(0xFFD5F5EE),
    ) {
        Text(
            text = text,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF0F766E),
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
        )
    }
}

private val StarFilledIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "StarFilled",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        path(fill = SolidColor(Color.Black)) {
            moveTo(12f, 2f)
            lineTo(14.81f, 8.63f)
            lineTo(22f, 9.24f)
            lineTo(16.54f, 13.97f)
            lineTo(18.18f, 21f)
            lineTo(12f, 17.27f)
            lineTo(5.82f, 21f)
            lineTo(7.46f, 13.97f)
            lineTo(2f, 9.24f)
            lineTo(9.19f, 8.63f)
            close()
        }
    }.build()
}
