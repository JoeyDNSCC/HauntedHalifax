package com.example.hauntedhalifax.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hauntedhalifax.MainViewModel
import com.mapbox.geojson.Point
import com.mapbox.maps.MapboxExperimental
import com.mapbox.maps.extension.compose.MapboxMap
import com.mapbox.maps.extension.compose.animation.viewport.rememberMapViewportState
import com.mapbox.maps.extension.compose.annotation.Marker
import com.mapbox.maps.extension.compose.style.MapStyle
import com.mapbox.maps.extension.compose.annotation.generated.PointAnnotation
import com.example.hauntedhalifax.R
import com.example.hauntedhalifax.data.RouteCoordinates
import com.example.hauntedhalifax.ui.theme.AnneRice
import com.example.hauntedhalifax.ui.theme.BodyFont
import com.example.hauntedhalifax.ui.theme.Creepy
import com.example.hauntedhalifax.ui.theme.GoosebumpsTheme
import com.example.hauntedhalifax.ui.theme.HalloweenTheme
import com.mapbox.maps.CameraOptions
import com.mapbox.maps.extension.compose.annotation.generated.PolylineAnnotation
import com.mapbox.maps.extension.compose.annotation.rememberIconImage
import com.mapbox.maps.extension.style.layers.properties.generated.LineJoin
import com.mapbox.maps.extension.style.layers.properties.generated.LineCap

@OptIn(MapboxExperimental::class, ExperimentalMaterial3Api::class)
@Composable
fun MapScreen(viewModel: MainViewModel) {

    val location = viewModel.location
    val ghostIcon = rememberIconImage(R.drawable.ghostpoi)
    val houseIcon = rememberIconImage(R.drawable.hauntedhouse)
    val churchIcon = rememberIconImage(R.drawable.churchicon)
    val graveyardIcon = rememberIconImage(R.drawable.graveyard)

    val currentTheme =
        if (viewModel.halloweenMode)
            HalloweenTheme
        else
            GoosebumpsTheme

    val mapStyle =
        if (viewModel.halloweenMode)
            "mapbox://styles/mattbutch/cmx522k0w003w01p76vscgnpw"
        else
            "mapbox://styles/mattbutch/cmwyzhrbm00sh01rz7fg95iqb"


    //Font
    val currentDisplayFont =
        if (viewModel.halloweenMode)
            AnneRice
        else
            Creepy




    if (location == null) {
        Text("Loading...")
    }
    else {
        val selected = viewModel.selectedPlace
        val lat = selected?.latitude ?: location.latitude
        val lng = selected?.longitude ?: location.longitude

        val mapViewportState = rememberMapViewportState {
            setCameraOptions {
                zoom(15.0)
                center(Point.fromLngLat(lng, lat))
                pitch(0.0)
                bearing(0.0)
            }
        }

        LaunchedEffect(viewModel.selectedRoute) {

            viewModel.selectedRoute?.let { route ->

                val routePoints = RouteCoordinates.decode(route.coordinates)

                if (routePoints.isNotEmpty()) {

                    mapViewportState.flyTo(
                        cameraOptions = CameraOptions.Builder()
                            .center(routePoints.first())
                            .zoom(16.0)
                            .pitch(0.0)
                            .bearing(0.0)
                            .build()
                    )
                }
            }
        }
        MapboxMap(
            Modifier.fillMaxSize(),
            mapViewportState = mapViewportState,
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
            }
        ) {
            Marker(
                point = Point.fromLngLat(location.longitude, location.latitude),
                text = "You are Here",
                color = currentTheme.primary,
                stroke = currentTheme.accent,
                innerColor = currentTheme.accent
            )
          
            viewModel.places.forEach { place ->
                val markerIcon =
                    if (
                        place.imageName == "st_paul_anglican_church" ||
                        place.imageName == "all_saints_cathedral"
                    ) {
                        churchIcon
                    }
                    else if (
                        place.imageName == "old_burying_ground"
                    ) {
                        graveyardIcon
                    }
                    else if (
                        place.imageName == "henry_house" ||
                        place.imageName == "waverley_inn" ||
                        place.imageName == "shirreff_hall" ||
                        place.imageName == "stoddard_house" ||
                        place.imageName == "caldwell_hill_house"
                    ) {
                        houseIcon
                    }
                    else {
                        ghostIcon
                    }


                val lat = place.latitude
                val lng = place.longitude
                if (lat != null && lng != null) {
                    PointAnnotation(
                        point = Point.fromLngLat(lng, lat)
                    ) {
                        iconImage = markerIcon
                        textField = place.name
                        textColor = Color.White
                        textHaloColor = currentTheme.accent
                        textHaloWidth = 0.75
                        textSize = 16.0
                        textOffset = listOf(0.0, 2.0)
                        interactionsState.onClicked {
                            viewModel.selectPlace(place)
                            true
                        }
                    }
                }
            }

            viewModel.selectedPlace?.let { place ->
                ModalBottomSheet(
                    onDismissRequest = { viewModel.selectPlace(null) },
                    containerColor = currentTheme.secondary,
                    contentColor = currentTheme.primary
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Header row
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Column(
                                modifier = Modifier
                                    .padding(16.dp)
                                    .weight(1f)
                            ) {
                                Text(
                                    text = place.name,
                                    style = MaterialTheme.typography.titleLarge,
                                    fontFamily = currentDisplayFont,
                                    fontSize = 24.sp,
                                    color = currentTheme.accent
                                )
                                Text(
                                    text = place.address,
                                    fontFamily = BodyFont,
                                    fontSize = 14.sp,
                                    color = currentTheme.accent
                                )
                            }

                            // TO-DO: center vertically
                            Button(
                                modifier = Modifier.padding(top = 20.dp, end=12.dp),
                                onClick = { viewModel.toggleFavourite(place) },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = currentTheme.accent,
                                    contentColor = currentTheme.primary
                                )
                            ) {
                                Text(
                                    if (viewModel.isSelectedFavourite)
                                        "REMOVE FAVE"
                                    else
                                        "ADD FAVE"
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        val imgId = when (place.imageName) {
                            "five_fishermen" -> R.drawable.five_fishermen
                            "citadel" -> R.drawable.citadel
                            "st_paul_anglican_church" -> R.drawable.st_paul_anglican_church
                            "alexander_keiths" -> R.drawable.alexander_keiths
                            "henry_house" -> R.drawable.henry_house
                            "waverley_inn" -> R.drawable.waverley_inn
                            "neptune_theatre" -> R.drawable.neptune_theatre
                            "old_burying_ground" -> R.drawable.old_burying_ground
                            "shirreff_hall" -> R.drawable.shirreff_hall
                            "stoddard_house" -> R.drawable.stoddard_house
                            "caldwell_hill_house" -> R.drawable.caldwell_hill_house
                            "mcnabs_island" -> R.drawable.mcnabs_island
                            "all_saints_cathedral" -> R.drawable.all_saints_cathedral
                            "chebucto_road_school" -> R.drawable.chebucto_road_school
                            "halifax_armoury" -> R.drawable.halifax_armoury
                            "halifax_club" -> R.drawable.halifax_club
                            else -> null
                        }

                        if (imgId != null) {
                            Image(
                                painter = painterResource(id=imgId),
                                contentDescription = place.name,
                                modifier = Modifier
                                    .padding(horizontal = 20.dp)
                                    .fillMaxWidth()
                                    .height(200.dp)
                                    .clip(RoundedCornerShape(12.dp)),
                                contentScale = ContentScale.Crop
                            )
                        }
                    }

                    Text(
                        text = place.description,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 30.dp, end = 14.dp),
                        fontFamily = BodyFont,
                        fontSize = 15.sp,
                        lineHeight = 22.sp,
                        textAlign = TextAlign.Justify,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
            // Draw the calculated walking route
            if (viewModel.directionsPoints.isNotEmpty()) {

                PolylineAnnotation(
                    points = viewModel.directionsPoints
                ) {
                    lineColor = currentTheme.accent
                    lineWidth = 6.0
                    lineOpacity = 1.0

                    lineBorderColor = currentTheme.primary
                    lineBorderWidth = 2.0

                    lineJoin = LineJoin.ROUND
                    //lineCap = lineCap.ROUND
                    // not sure why this import isnt working
                }
            }
        }
    }
}
