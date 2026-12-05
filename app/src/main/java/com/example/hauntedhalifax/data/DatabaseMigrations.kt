package com.example.hauntedhalifax.data

import androidx.room3.migration.Migration
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL

val MIGRATION_1_2 = object : Migration(1, 2) {
    override suspend fun migrate(connection: SQLiteConnection) {
        connection.execSQL(
            "CREATE TABLE IF NOT EXISTS `Favourite` " +
                    "(`placeId` INTEGER NOT NULL, PRIMARY KEY(`placeId`))"
        )
    }
}