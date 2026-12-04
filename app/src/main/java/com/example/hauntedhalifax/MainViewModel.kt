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
import com.example.hauntedhalifax.data.HauntedPlace
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import kotlinx.coroutines.launch

class MainViewModel(app: Application) : AndroidViewModel(app) {

    private val db = Room.databaseBuilder<AppDatabase>(app, "haunted_halifax.db")
        .createFromAsset("database/haunted_halifax.db")
        .build()

    private val dao = db.hauntedPlaceDao()

    var places by mutableStateOf<List<HauntedPlace>>(emptyList())
        private set

    var selectedPlace by mutableStateOf<HauntedPlace?>(null)
        private set

    fun selectPlace(place: HauntedPlace?) {
        selectedPlace = place
    }

    init {
        viewModelScope.launch {
            places = dao.getAll()
        }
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