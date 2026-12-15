package com.example.hauntedhalifax.components

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.Route
import androidx.compose.material3.AlertDialogDefaults.containerColor
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.hauntedhalifax.MainViewModel
import com.example.hauntedhalifax.ui.screens.FavouritesScreen
import com.example.hauntedhalifax.ui.screens.MapScreen
import com.example.hauntedhalifax.ui.screens.RoutesScreen
import com.example.hauntedhalifax.ui.theme.AnneRice
import com.example.hauntedhalifax.ui.theme.BodyFont
import com.example.hauntedhalifax.ui.theme.Creepy
import com.example.hauntedhalifax.ui.theme.GoosebumpsTheme
import com.example.hauntedhalifax.ui.theme.HalloweenDarkGrey
import com.example.hauntedhalifax.ui.theme.HalloweenOrange
import com.example.hauntedhalifax.ui.theme.HalloweenTheme
import com.example.hauntedhalifax.ui.theme.LightGreen
import com.example.hauntedhalifax.ui.theme.NavyBlue

//This OptIn is for the TopAppBar.
@OptIn(ExperimentalMaterial3Api::class)
@Composable


fun Navigation(viewModel: MainViewModel) {


    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    //Variables to switch from regular to dark mode
    //Colour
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

    // Begin: Ask permission to get device location.
    // Note: If permission is previously granted, the dialog won't appear and refreshLocation() will get called.
    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { results ->
        if (results.values.any { it }) { //
            viewModel.refreshLocation() // call a function to get the current location for device
        }
    }

    LaunchedEffect(Unit) {
        launcher.launch(
            arrayOf(
                Manifest.permission.ACCESS_COARSE_LOCATION,
                Manifest.permission.ACCESS_FINE_LOCATION
            )
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                colors = topAppBarColors(
                    containerColor = currentTheme.background
                ),
                title = {
                    Text(
                        // just a switch case with different syntax
                        // changes text depending on screen
                        text = when (currentRoute) {
                            "map" -> "Haunted Halifax"
                            "favourites" -> "Favourites"
                            "routes" -> "Routes"
                            else -> "Haunted Halifax"
                        },
                        color = currentTheme.accent,
                        fontFamily = currentDisplayFont,
                        fontSize = 28.sp
                    )
                },
                actions = {

                    Switch(
                        checked = viewModel.halloweenMode,
                        onCheckedChange = {
                            viewModel.toggleTheme()
                        },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = HalloweenOrange,
                            checkedTrackColor = HalloweenDarkGrey,

                            uncheckedThumbColor = LightGreen,
                            uncheckedTrackColor = NavyBlue
                        )
                    )

                }
            )


        },
        bottomBar = {
            NavigationBar(containerColor = currentTheme.background) {
                // this is the map button
                // copy/paste this element and change the relevant parts to create a new navbar item
                NavigationBarItem(
                    selected = currentRoute == "map",
                    onClick = {
                        navController.navigate("map") {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        } // for the NavHost
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Map,
                            contentDescription = "Map",
                            tint = currentTheme.accent
                        )
                    },

                    label = {
                        Text(
                            text = "Map",
                            color = currentTheme.accent,
                            fontFamily = BodyFont
                        )
                    }
                )
                NavigationBarItem(
                    selected = currentRoute == "favourites",
                    onClick = {
                        navController.navigate("favourites") {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Favorite,
                            contentDescription = "Favourite Icon",
                            tint = currentTheme.accent
                        )
                    },
                    label = {
                        Text(
                            text = "Favourites",
                            color = currentTheme.accent,
                            fontFamily = BodyFont
                        )
                    }
                )
                NavigationBarItem(
                    selected = currentRoute == "routes",
                    onClick = {
                        navController.navigate("routes") {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Route,
                            contentDescription = "Routes Icon",
                            tint = currentTheme.accent
                        )
                    },
                    label = {
                        Text(
                            text = "Routes",
                            color = currentTheme.accent,
                            fontFamily = BodyFont
                        )
                    }
                )

            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = "map",
            modifier = Modifier.padding(innerPadding)
        ) {
            // route strings and their result go here
            composable("map") {
                MapScreen(viewModel)
            }
            composable("favourites") {
                FavouritesScreen(viewModel, onPlaceClick = {navController.navigate("map")})
            }
            composable("routes") {
                RoutesScreen(
                    viewModel = viewModel,
                    onRouteClick = { route ->
                        viewModel.selectRoute(route)
                        navController.navigate("map")
                    }
                )
            }

        }
    }
}


