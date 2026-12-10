package com.example.hauntedhalifax.data

import com.mapbox.geojson.Point
import org.json.JSONArray

object RouteCoordinates {

    // JSON string = list of map points
    fun decode(json: String): List<Point> = try {
        val arr = JSONArray(json)
        List(arr.length()) { i ->
            val pair = arr.getJSONArray(i)
            Point.fromLngLat(pair.getDouble(0), pair.getDouble(1))
        }
    } catch (e: Exception) {
        emptyList()
    }
}