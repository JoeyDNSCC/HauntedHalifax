package com.example.hauntedhalifax.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.hauntedhalifax.MainViewModel
import com.example.hauntedhalifax.ui.theme.BackgroundBlack
import com.example.hauntedhalifax.ui.theme.LightGreen
import com.example.hauntedhalifax.ui.theme.LightPurple
import com.example.hauntedhalifax.ui.theme.NavyBlue

@Composable
fun FavouritesScreen(viewModel: MainViewModel) {

    // this temporarily will use viewModel.places
    // instead of favourites
    // as the functionality has yet to be implemented

    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundBlack)
    ) {
        items(items = viewModel.places) { item ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 2.dp
                ),
                colors = CardDefaults.cardColors(
                    containerColor = NavyBlue
                )
            ) {
                Row() {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = item.name,
                            color = LightGreen
                        )
                        Text(
                            text = item.address,
                            color = LightGreen
                        )
                    }
                }

                // delete button goes here

            }
        }
    }
}