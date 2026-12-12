package com.example.hauntedhalifax.data

import androidx.room3.Dao
import androidx.room3.Query

@Dao
interface RouteDao {
    @Query("SELECT * FROM Route ORDER BY name")
    suspend fun getAll(): List<Route>

    @Query("SELECT * FROM Route WHERE id = :id")
    suspend fun getById(id: Int): Route?

}