package com.example.hauntedhalifax

import android.annotation.SuppressLint
import android.app.Application
import android.location.Location
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room3.Room
import com.example.hauntedhalifax.data.AppDatabase
import com.example.hauntedhalifax.data.Favourite
import com.example.hauntedhalifax.data.HauntedPlace
import com.example.hauntedhalifax.data.MIGRATION_1_2
import com.example.hauntedhalifax.data.MIGRATION_2_3
import com.example.hauntedhalifax.data.MapboxDirectionsService
import com.example.hauntedhalifax.data.Route
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.mapbox.geojson.Point
import kotlinx.coroutines.launch

class MainViewModel(app: Application) : AndroidViewModel(app) {

    private val db = Room.databaseBuilder<AppDatabase>(app, "haunted_halifax.db")
        .createFromAsset("database/haunted_halifax.db")
        .addMigrations(MIGRATION_1_2, MIGRATION_2_3)
        .build()

    private val dao = db.hauntedPlaceDao()
    private val favDao = db.favouriteDao()
    private val routeDao = db.routeDao()

    var places by mutableStateOf<List<HauntedPlace>>(emptyList())
        private set

    var selectedPlace by mutableStateOf<HauntedPlace?>(null)
        private set

    var favourites by mutableStateOf<List<HauntedPlace>>(emptyList())
        private set

    var isSelectedFavourite by mutableStateOf(false)
        private set

    var routes by mutableStateOf<List<Route>>(emptyList())
        private set

    var selectedRoute by mutableStateOf<Route?>(null)
        private set

    var directionsPoints by mutableStateOf<List<Point>>(emptyList())
        private set

    var isLoadingDirections by mutableStateOf(false)
        private set

    var directionsError by mutableStateOf<String?>(null)
        private set

    private val mapboxAccessToken =
        app.getString(R.string.mapbox_access_token)

    fun selectPlace(place: HauntedPlace?) {
        selectedPlace = place
        viewModelScope.launch {
            isSelectedFavourite = place != null && favDao.isFavourite(place.id)
        }
    }

    fun selectRoute(route: Route?) {

        selectedRoute = route

        // Clear the previous route
        directionsPoints = emptyList()
        directionsError = null

        if (route == null) return

        viewModelScope.launch {

            isLoadingDirections = true

            try {
                directionsPoints =
                    MapboxDirectionsService.getWalkingRoute(
                        coordinatesJson = route.coordinates,
                        accessToken = mapboxAccessToken
                    )

            } catch (e: Exception) {
                directionsError = e.message
                Log.e(
                    "MainViewModel",
                    "Failed to retrieve walking directions",
                    e
                )

            } finally {
                isLoadingDirections = false
            }
        }
    }

    fun toggleFavourite(place: HauntedPlace) {
        viewModelScope.launch {
            if (favDao.isFavourite(place.id)) {
                favDao.removeFavourite(place.id)
            } else {
                favDao.addFavourite(Favourite(place.id))
            }
            favourites = favDao.getFavourites()
            isSelectedFavourite = selectedPlace?.let { favDao.isFavourite(it.id) } ?: false
        }
    }

    init {
        viewModelScope.launch {
            places = dao.getAll()
            favourites = favDao.getFavourites()
            routes = routeDao.getAll()
        }
    }
    //Goosebumps/Halloween switcher
    var halloweenMode by mutableStateOf(false)
    fun toggleTheme() {
        halloweenMode = !halloweenMode
    }

    private val fusedLocationClient = LocationServices.getFusedLocationProviderClient(app)
    var location by mutableStateOf<Location?>(null) // NOTE: import Android's built-in Location class  android.location.Location
        private set
    @SuppressLint("MissingPermission") // silence warning
    fun refreshLocation() {
        fusedLocationClient
            .getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, null)
            .addOnSuccessListener { result ->
                location = result
                val latlng = "lat: ${location?.latitude}, lng: ${location?.longitude}"
                Log.i("MainViewModel", "Phone is location at $latlng.")
            }
    }

}