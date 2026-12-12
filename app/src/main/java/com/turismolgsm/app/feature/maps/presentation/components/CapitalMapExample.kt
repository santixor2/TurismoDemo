package com.turismolgsm.app.feature.maps.presentation.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.turismolgsm.app.R
import com.turismolgsm.app.feature.maps.presentation.viewmodel.MapUiState
import kotlinx.coroutines.launch
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import org.maplibre.compose.camera.CameraPosition
import org.maplibre.compose.camera.rememberCameraState
import org.maplibre.compose.expressions.dsl.asString
import org.maplibre.compose.expressions.dsl.const
import org.maplibre.compose.expressions.dsl.feature
import org.maplibre.compose.expressions.dsl.image
import org.maplibre.compose.expressions.dsl.offset
import org.maplibre.compose.expressions.value.SymbolAnchor
import org.maplibre.compose.layers.SymbolLayer
import org.maplibre.compose.map.MaplibreMap
import org.maplibre.compose.sources.GeoJsonData
import org.maplibre.compose.sources.rememberGeoJsonSource
import org.maplibre.compose.style.BaseStyle
import org.maplibre.spatialk.geojson.Feature
import org.maplibre.spatialk.geojson.FeatureCollection
import org.maplibre.spatialk.geojson.Point
import org.maplibre.spatialk.geojson.Position

@Composable
fun CapitalMapExample(
    uiState: MapUiState,
    modifier: Modifier = Modifier
) {
    val scope = rememberCoroutineScope()
    val initialPosition = remember(uiState.visibleFoodPlaces) {
        uiState.visibleFoodPlaces
            .firstOrNull { it.latitude != 0.0 && it.longitude != 0.0 }
            ?.let { Position(longitude = it.longitude, latitude = it.latitude) }
            ?: Position(longitude = -58.3816, latitude = -34.6037)
    }
    val cameraState = rememberCameraState(
        firstPosition = CameraPosition(
            target = initialPosition,
            zoom = 13.0
        )
    )
    val foodFeatures = remember(uiState.visibleFoodPlaces) {
        FeatureCollection(
            uiState.visibleFoodPlaces.map { food ->
                Feature(
                    geometry = Point(
                        Position(
                            longitude = food.longitude,
                            latitude = food.latitude
                        )
                    ),
                    properties = buildJsonObject {
                        put("id", food.id)
                        put("name", food.name)
                    }
                )
            }
        )
    }

    Box(modifier = modifier.fillMaxSize()) {
        MaplibreMap(
            modifier = Modifier.fillMaxSize(),
            baseStyle = BaseStyle.Uri("https://basemaps.cartocdn.com/gl/voyager-gl-style/style.json"),
            cameraState = cameraState
        ) {
            val pinPainter = painterResource(id = R.drawable.ic_map_test)

            val source = rememberGeoJsonSource(
                data = GeoJsonData.Features(foodFeatures)
            )

            SymbolLayer(
                id = "food-pins-layer",
                source = source,
                // Ícono
                iconImage = image(pinPainter),
                iconSize = const(1.2f),
                iconAnchor = const(SymbolAnchor.Bottom),
                iconAllowOverlap = const(true),
                // Texto arriba del ícono
                textField = feature["name"].asString().cast(),
                textSize = const(13.sp),
                textAnchor = const(SymbolAnchor.Bottom),
                textOffset = offset(0f.em, (-2.5f).em),
                textColor = const(Color(0xFF1A1A1A)),
                textHaloColor = const(Color.White),
                textHaloWidth = const(1.5.dp),
                textAllowOverlap = const(true)
            )
        }

        MapZoomControls(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 16.dp, bottom = 32.dp),
            onZoomIn = {
                scope.launch {
                    val current = cameraState.position
                    cameraState.animateTo(
                        finalPosition = current.copy(
                            zoom = (current.zoom + 1.0).coerceAtMost(20.0)
                        )
                    )
                }
            },
            onZoomOut = {
                scope.launch {
                    val current = cameraState.position
                    cameraState.animateTo(
                        finalPosition = current.copy(
                            zoom = (current.zoom - 1.0).coerceAtLeast(0.0)
                        )
                    )
                }
            }
        )
    }
}

@Composable
fun MapZoomControls(
    onZoomIn: () -> Unit,
    onZoomOut: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 4.dp
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            IconButton(
                onClick = onZoomIn,
                modifier = Modifier.size(44.dp)
            ) {
                Text(
                    text = "+",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            HorizontalDivider(modifier = Modifier.size(width = 28.dp, height = 1.dp))

            IconButton(
                onClick = onZoomOut,
                modifier = Modifier.size(44.dp)
            ) {
                Text(
                    text = "−",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
