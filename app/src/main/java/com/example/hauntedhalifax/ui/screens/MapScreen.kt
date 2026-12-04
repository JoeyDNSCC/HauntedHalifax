//TODO: Style bottom sheet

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
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hauntedhalifax.MainViewModel
import com.example.hauntedhalifax.data.HauntedLocation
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
import com.example.hauntedhalifax.ui.theme.BodyFont
import com.example.hauntedhalifax.ui.theme.Creepy
import com.mapbox.maps.extension.compose.annotation.IconImage
//icon stuff
import com.mapbox.maps.extension.compose.annotation.rememberIconImage

@OptIn(MapboxExperimental::class, ExperimentalMaterial3Api::class)
@Composable
fun MapScreen(viewModel: MainViewModel) {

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
                    style = "mapbox://styles/mattbutch/cmwyzhrbm00sh01rz7fg95iqb"
                )
            },
        ) {
            Marker(
                point = Point.fromLngLat(location.longitude, location.latitude),
                text = "You are Here",
                color = NavyBlue,
                stroke = LightGreen,
                innerColor = LightGreen
            )
          
            viewModel.places.forEach { place ->
                val lat = place.latitude
                val lng = place.longitude
                if (lat != null && lng != null) {
                    PointAnnotation(
                        point = Point.fromLngLat(lng, lat)
                    ) {
                        iconImage = ghostIcon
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
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.onSurface
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 18.dp, end = 18.dp, top = 12.dp, bottom = 24.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = place.name,
                            style = MaterialTheme.typography.titleLarge,
                            fontFamily = Creepy,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = place.address,
                            fontFamily = BodyFont,
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )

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
                    // for buttons
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(start = 40.dp, end = 14.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = {},
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary
                            )
                        ) {
                            Text(
                                text = "Button 1",
                                fontFamily = BodyFont
                            )
                        }
                        Button(
                            onClick = {},
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary
                            )
                        ) {
                            Text(
                                text = "Button 2",
                                fontFamily = BodyFont
                            )
                        }
                        Button(
                            onClick = {},
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary
                            )
                        ) {
                            Text(
                                text = "Button 3",
                                fontFamily = BodyFont
                            )
                        }
                    }
                }
            }
        }
    }
}
