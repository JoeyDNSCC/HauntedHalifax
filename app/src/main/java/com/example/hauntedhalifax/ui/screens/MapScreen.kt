package com.example.hauntedhalifax.ui.screens

import android.icu.text.UnicodeSetSpanner
import android.location.Location
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.hauntedhalifax.MainViewModel
import com.example.hauntedhalifax.ui.theme.LightGreen
import com.example.hauntedhalifax.ui.theme.NavyBlue
import com.mapbox.geojson.Point
//import com.mapbox.maps.Image
import com.mapbox.maps.MapboxExperimental
import com.mapbox.maps.extension.compose.MapboxMap
import com.mapbox.maps.extension.compose.animation.viewport.rememberMapViewportState
import com.mapbox.maps.extension.compose.annotation.Marker
import com.mapbox.maps.plugin.attribution.Attribution
import com.mapbox.maps.plugin.scalebar.ScaleBar
import com.mapbox.maps.Style
import com.mapbox.maps.extension.compose.style.MapStyle
import com.mapbox.maps.extension.compose.annotation.generated.PointAnnotation
import com.example.hauntedhalifax.R
import com.example.hauntedhalifax.ui.theme.GoosebumpsTheme
import com.example.hauntedhalifax.ui.theme.HalloweenTheme
import com.mapbox.maps.extension.compose.annotation.IconImage
//icon stuff
import com.mapbox.maps.extension.compose.annotation.rememberIconImage

@OptIn(MapboxExperimental::class)
@Composable
fun MapScreen(viewModel: MainViewModel) {
//Colour mode switching
    val mapStyle =
        if (viewModel.halloweenMode)
            "mapbox://styles/mattbutch/cmx522k0w003w01p76vscgnpw"
        else
            "mapbox://styles/mattbutch/cmwyzhrbm00sh01rz7fg95iqb"
    val currentTheme =
        if (viewModel.halloweenMode)
            HalloweenTheme
        else
            GoosebumpsTheme



    val location = viewModel.location
    val ghostIcon = rememberIconImage(R.drawable.ghostpoi
    )

    if (location == null) {
        Text("Loading...")
    } 
    else {

        //
        MapboxMap(
            Modifier.fillMaxSize(),
            mapViewportState = rememberMapViewportState {
                setCameraOptions {
                    zoom(15.0)
                    center(Point.fromLngLat(location.longitude, location.latitude))
                    pitch(0.0)
                    bearing(0.0)
                }
            },
            scaleBar = {
                ScaleBar(Modifier.padding(top = 60.dp))
            },
            logo = {
                Logo(Modifier.padding(bottom = 40.dp))
            },
            attribution = {
                Attribution(Modifier.padding(bottom = 40.dp))
            },
            style = {

                MapStyle(
                    style = mapStyle
                )
            },
        ) {
            Marker(
                point = Point.fromLngLat(location.longitude, location.latitude),
                text = "You are Here",
                color = currentTheme.primary,
                stroke = currentTheme.accent,
                innerColor = currentTheme.accent
            )
          
            viewModel.places.forEach { place ->
                val lat = place.latitude
                val lng = place.longitude
                if (lat != null && lng != null) {
                    PointAnnotation(
                        point = Point.fromLngLat(lng, lat)
                    ) {
                        iconImage = ghostIcon

                        textField = place.name

                        textColor = Color.White

                        textHaloColor = currentTheme.accent
                        textHaloWidth = 0.75

                        textSize = 16.0

                        textOffset = listOf(0.0, 2.0)

                        iconHaloColor = currentTheme.accent
                        iconHaloWidth = 3.0
                        iconHaloBlur = 1.5
                    }

                }
            }
        }
    }
}
