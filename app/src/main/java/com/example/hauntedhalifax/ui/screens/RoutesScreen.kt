package com.example.hauntedhalifax.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hauntedhalifax.MainViewModel
import com.example.hauntedhalifax.data.Route
import com.example.hauntedhalifax.ui.theme.AnneRice
import com.example.hauntedhalifax.ui.theme.BodyFont
import com.example.hauntedhalifax.ui.theme.Creepy
import com.example.hauntedhalifax.ui.theme.GoosebumpsTheme
import com.example.hauntedhalifax.ui.theme.HalloweenTheme

@Composable
fun RoutesScreen(
    viewModel: MainViewModel,
    onRouteClick: (Route) -> Unit
) {
    val currentTheme =
        if (viewModel.halloweenMode)
            HalloweenTheme
        else
            GoosebumpsTheme

    val currentDisplayFont =
        if (viewModel.halloweenMode)
            AnneRice
        else
            Creepy

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(16.dp),
        modifier = Modifier
            .fillMaxSize()
            .background(color = currentTheme.primary)
    ) {
        if (viewModel.routes.isEmpty()) {
            item {
                Text("No routes available yet.",
                    modifier = Modifier.padding(16.dp),
                    color = currentTheme.accent
                )
            }
        } else {
            items(items = viewModel.routes) { route ->
                val formattedDistance = if (route.distance >= 1000) {
                    String.format("%.1f km", route.distance / 1000.0)
                } else {
                    "${route.distance.toInt()} m"
                }

                val formattedTime = if (route.estimatedMinutes >= 60) {
                    val hours = route.estimatedMinutes / 60
                    val mins = route.estimatedMinutes % 60
                    if (mins == 0) {
                        "$hours hr"
                    } else {
                        "$hours hr $mins min(s)"
                    }
                } else {
                    "${route.estimatedMinutes} min(s)"
                }

                Card(
                    onClick = {
                        onRouteClick(route)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = currentTheme.secondary
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Text(
                            text = route.name,
                            fontFamily = currentDisplayFont,
                            fontSize = 20.sp,
                            color = currentTheme.accent
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = route.description,
                            color = currentTheme.accent
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Distance: $formattedDistance",
                                color = currentTheme.accent
                            )
                            Text(
                                text = "Time: $formattedTime",
                                color = currentTheme.accent
                            )
                        }
                    }
                }
            }
        }
    }
}
