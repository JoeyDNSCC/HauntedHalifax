
package com.example.hauntedhalifax.data

import android.net.Uri
import com.mapbox.geojson.Point
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

object MapboxDirectionsService {

    suspend fun getWalkingRoute(
        coordinatesJson: String,
        accessToken: String
    ): List<Point> = withContext(Dispatchers.IO) {

        // Decode the original route destinations
        val destinations = RouteCoordinates.decode(coordinatesJson)

        require(destinations.size >= 2) {
            "A route requires at least two destinations."
        }

        require(destinations.size <= 25) {
            "Mapbox supports a maximum of 25 coordinates."
        }

        // Convert points into longitude,latitude pairs
        val coordinates = destinations.joinToString(";") { point ->
            "${point.longitude()},${point.latitude()}"
        }

        // Build the Directions API URL
        val url = Uri.parse(
            "https://api.mapbox.com/directions/v5/mapbox/walking/$coordinates"
        ).buildUpon()
            .appendQueryParameter("geometries", "geojson")
            .appendQueryParameter("overview", "full")
            .appendQueryParameter("steps", "true")
            .appendQueryParameter("access_token", accessToken)
            .build()
            .toString()

        val connection = URL(url).openConnection() as HttpURLConnection

        try {
            connection.requestMethod = "GET"
            connection.connectTimeout = 15000
            connection.readTimeout = 15000

            val responseCode = connection.responseCode

            val responseStream =
                if (responseCode in 200..299) {
                    connection.inputStream
                } else {
                    connection.errorStream
                }

            val response = responseStream
                .bufferedReader()
                .use { it.readText() }

            if (responseCode !in 200..299) {
                throw Exception("Directions API error: $response")
            }

            val json = JSONObject(response)

            if (json.optString("code") != "Ok") {
                throw Exception(
                    "Directions API returned: ${json.optString("code")}"
                )
            }

            // Get the first recommended route
            val route = json.getJSONArray("routes")
                .getJSONObject(0)

            // Extract the GeoJSON geometry
            val geometry = route.getJSONObject("geometry")

            // Convert returned coordinates into Mapbox Points
            RouteCoordinates.decode(
                geometry.getJSONArray("coordinates").toString()
            )

        } finally {
            connection.disconnect()
        }
    }
}
