package com.example.hauntedhalifax.data

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.Query

@Dao
interface FavouriteDao {

    @Insert
    suspend fun addFavourite(favourite: Favourite)

    @Query("DELETE FROM Favourite WHERE placeId = :placeId")
    suspend fun removeFavourite(placeId: Int)

    @Query("""
        SELECT HauntedPlace.* FROM HauntedPlace
        INNER JOIN Favourite
        ON HauntedPlace.id = Favourite.placeId"""
    )
    suspend fun getFavourites(): List<HauntedPlace>

    @Query("SELECT EXISTS(SELECT 1 FROM Favourite WHERE placeId = :placeId)")
    suspend fun isFavourite(placeId: Int): Boolean
}