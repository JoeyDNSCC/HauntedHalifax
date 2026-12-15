package com.example.hauntedhalifax.data

import androidx.room3.Database
import androidx.room3.RoomDatabase

@Database(
    entities = [HauntedPlace::class, Favourite::class, Route::class],
    version = 3)
abstract class AppDatabase : RoomDatabase() {
    abstract fun hauntedPlaceDao(): HauntedPlaceDao

    abstract fun favouriteDao(): FavouriteDao

    abstract fun routeDao(): RouteDao
}