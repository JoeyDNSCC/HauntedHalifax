package com.example.hauntedhalifax.data

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query

@Dao
interface HauntedPlaceDao {
    @Query("SELECT * FROM HauntedPlace")
    suspend fun getAll(): List<HauntedPlace>

    @Query("SELECT * FROM HauntedPlace WHERE id = :id")
    suspend fun getById(id: Int): HauntedPlace?

    @Insert
    suspend fun insertAll(vararg places: HauntedPlace)

    @Delete
    suspend fun delete(place: HauntedPlace)
}