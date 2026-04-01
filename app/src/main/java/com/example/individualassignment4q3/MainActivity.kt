package com.example.individualassignment4q3

import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.individualassignment4q3.ui.theme.IndividualAssignment4Q3Theme
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.JointType
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Polygon
import com.google.maps.android.compose.Polyline
import com.google.maps.android.compose.rememberCameraPositionState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            IndividualAssignment4Q3Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    PolylinePolygonScreen()
                }
            }
        }
    }
}

@Composable
fun PolylinePolygonScreen() {
    val hikingTrailPoints = listOf(
        LatLng(37.7694, -122.4862),
        LatLng(37.7680, -122.4820),
        LatLng(37.7665, -122.4780),
        LatLng(37.7648, -122.4745),
        LatLng(37.7630, -122.4708)
    )

    val parkPolygonPoints = listOf(
        LatLng(37.7715, -122.4875),
        LatLng(37.7715, -122.4760),
        LatLng(37.7645, -122.4760),
        LatLng(37.7645, -122.4875)
    )

    var infoText by remember { mutableStateOf("Tap the trail or park to view information.") }

    var polylineColor by remember { mutableIntStateOf(AndroidColor.BLUE) }
    var polygonStrokeColor by remember { mutableIntStateOf(AndroidColor.RED) }
    var polygonFillColor by remember { mutableIntStateOf(AndroidColor.argb(90, 0, 200, 0)) }

    var polylineWidth by remember { mutableFloatStateOf(12f) }
    var polygonWidth by remember { mutableFloatStateOf(6f) }

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(
            LatLng(37.7680, -122.4810),
            14f
        )
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = infoText,
            modifier = Modifier.padding(12.dp),
            style = MaterialTheme.typography.bodyMedium
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Polyline width: ${polylineWidth.toInt()}")
            Slider(
                value = polylineWidth,
                onValueChange = { polylineWidth = it },
                valueRange = 4f..30f
            )

            Text("Polygon border width: ${polygonWidth.toInt()}")
            Slider(
                value = polygonWidth,
                onValueChange = { polygonWidth = it },
                valueRange = 2f..20f
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(onClick = { polylineColor = AndroidColor.BLUE }) {
                    Text("Blue Trail")
                }
                Button(onClick = { polylineColor = AndroidColor.MAGENTA }) {
                    Text("Purple Trail")
                }
                Button(onClick = { polylineColor = AndroidColor.GREEN }) {
                    Text("Green Trail")
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(onClick = {
                    polygonStrokeColor = AndroidColor.RED
                    polygonFillColor = AndroidColor.argb(90, 255, 0, 0)
                }) {
                    Text("Red Area")
                }
                Button(onClick = {
                    polygonStrokeColor = AndroidColor.rgb(255, 140, 0)
                    polygonFillColor = AndroidColor.argb(90, 255, 140, 0)
                }) {
                    Text("Orange Area")
                }
                Button(onClick = {
                    polygonStrokeColor = AndroidColor.rgb(0, 120, 0)
                    polygonFillColor = AndroidColor.argb(90, 0, 180, 0)
                }) {
                    Text("Green Area")
                }
            }
        }

        GoogleMap(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .height(400.dp),
            cameraPositionState = cameraPositionState
        ) {
            Polyline(
                points = hikingTrailPoints,
                clickable = true,
                color = Color(polylineColor),
                width = polylineWidth,
                jointType = JointType.ROUND,
                onClick = {
                    infoText = "Hiking Trail: Scenic trail route with multiple turns through the park."
                }
            )

            Polygon(
                points = parkPolygonPoints,
                clickable = true,
                fillColor = Color(polygonFillColor),
                strokeColor = Color(polygonStrokeColor),
                strokeWidth = polygonWidth,
                geodesic = false,
                onClick = {
                    infoText = "Park Area: Highlighted recreation area / area of interest."
                }
            )
        }
    }
}
