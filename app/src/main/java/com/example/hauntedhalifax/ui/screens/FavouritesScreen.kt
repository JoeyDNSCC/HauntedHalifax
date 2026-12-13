package com.example.hauntedhalifax.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hauntedhalifax.MainViewModel
import com.example.hauntedhalifax.ui.theme.AnneRice
import com.example.hauntedhalifax.ui.theme.BackgroundBlack
import com.example.hauntedhalifax.ui.theme.Creepy
import com.example.hauntedhalifax.ui.theme.GoosebumpsTheme
import com.example.hauntedhalifax.ui.theme.HalloweenTheme
import com.example.hauntedhalifax.ui.theme.LightGreen
import com.example.hauntedhalifax.ui.theme.NavyBlue

@Composable
fun FavouritesScreen(
    viewModel: MainViewModel,
    onPlaceClick: () -> Unit
) {
    val currentTheme =
        if (viewModel.halloweenMode)
            HalloweenTheme
        else
            GoosebumpsTheme
    //Font
    val currentDisplayFont =
        if (viewModel.halloweenMode)
            AnneRice
        else
            Creepy

    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(16.dp),
        modifier = Modifier
            .fillMaxSize()
            .background(currentTheme.primary)
    ) {
        if (viewModel.favourites.isEmpty()) {
            item {
                Text("No favourites yet,\nadd some on the map screen and you will see them here.",
                    modifier = Modifier.padding(16.dp),
                    color = currentTheme.accent
                )
            }
        } else {
            items(items = viewModel.favourites) { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            viewModel.selectPlace(item)
                            onPlaceClick()
                        },
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 2.dp
                    ),
                    colors = CardDefaults.cardColors(
                        containerColor = currentTheme.secondary
                    )
                ) {
                    Row {
                        Column(
                            modifier = Modifier
                                .padding(16.dp)
                                .weight(1f)
                        ) {
                            Text(
                                text = item.name,
                                fontFamily = currentDisplayFont,
                                fontSize = 20.sp,
                                color = currentTheme.accent
                            )
                            Text(
                                text = item.address,
                                color = currentTheme.accent
                            )
                        }
                        Button(
                            modifier = Modifier.padding(top = 20.dp, bottom=20.dp, end=12.dp),
                            onClick = { viewModel.toggleFavourite(item) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = currentTheme.accent,
                                contentColor = currentTheme.primary
                            )
                        ) {
                            Text("Remove")
                        }
                    }
                }
            }
        }
    }
}