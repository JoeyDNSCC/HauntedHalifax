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

val MIGRATION_2_3 = object : Migration(2, 3) {
    override suspend fun migrate(connection: SQLiteConnection) {
        connection.execSQL(
            "CREATE TABLE IF NOT EXISTS `Route` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                    "`name` TEXT NOT NULL, `description` TEXT NOT NULL, `coordinates` TEXT NOT NULL, " +
                    "`distance` REAL NOT NULL, `estimatedMinutes` INTEGER NOT NULL)"
        )
        // 6 generated routes
        // Route 1: Argyle Street Ghost Walk
        connection.execSQL("INSERT OR IGNORE INTO `Route` (`id`, `name`, `description`, `coordinates`, `distance`, `estimatedMinutes`) VALUES (" +
                "1, 'Argyle Street Ghost Walk', 'A short downtown stroll linking four haunted stops around Argyle and Hollis Street: Five Fishermen, St. Paul''s, Neptune Theatre and The Halifax Club.', " +
                "'[[-63.575366,44.6479],[-63.574539,44.647418],[-63.574066,44.645901],[-63.572715,44.647193]]', " +
                "550.0, 5)")

        // Route 2: Barrington Street Haunts
        connection.execSQL("INSERT OR IGNORE INTO `Route` (`id`, `name`, `description`, `coordinates`, `distance`, `estimatedMinutes`) VALUES (" +
                "2, 'Barrington Street Haunts', 'Four heritage stops on the south end of Barrington Street: Waverley Inn, The Henry House, Stoddard House and the Old Burying Ground.', " +
                "'[[-63.570818,44.64038],[-63.57123,44.64126],[-63.571571,44.643001],[-63.572745,44.643428]]', " +
                "500.0, 5)")

        // Route 3: Waterfront to the Citadel
        connection.execSQL("INSERT OR IGNORE INTO `Route` (`id`, `name`, `description`, `coordinates`, `distance`, `estimatedMinutes`) VALUES (" +
                "3, 'Waterfront to the Citadel', 'Start at Alexander Keith''s Brewery on the waterfront, work uphill through downtown and finish at Halifax Citadel.', " +
                "'[[-63.570119,44.644471],[-63.572715,44.647193],[-63.574539,44.647418],[-63.579605,44.647489]]', " +
                "1140.0, 15)")

        // Route 4: Hilltop Churches and Armoury
        connection.execSQL("INSERT OR IGNORE INTO `Route` (`id`, `name`, `description`, `coordinates`, `distance`, `estimatedMinutes`) VALUES (" +
                "4, 'Hilltop Churches and Armoury', 'A longer loop around Citadel Hill: St. Paul''s, the Citadel, All Saints Cathedral and the Halifax Armoury.', " +
                "'[[-63.574539,44.647418],[-63.579605,44.647489],[-63.580597,44.64016],[-63.587809,44.651429]]', " +
                "3250.0, 40)")

        // Route 5: West End Campus Chills
        connection.execSQL("INSERT OR IGNORE INTO `Route` (`id`, `name`, `description`, `coordinates`, `distance`, `estimatedMinutes`) VALUES (" +
                "5, 'West End Campus Chills', 'A longer route through the west end: Shirreff Hall, the Caldwell-Hill House and the old Chebucto Road School.', " +
                "'[[-63.594585,44.634755],[-63.589101,44.643688],[-63.597364,44.65024]]', " +
                "2580.0, 30)")

        // Route 6: The Grand Haunted Tour
        connection.execSQL("INSERT OR IGNORE INTO `Route` (`id`, `name`, `description`, `coordinates`, `distance`, `estimatedMinutes`) VALUES (" +
                "6, 'The Grand Haunted Tour', 'Eleven downtown haunted stops in one long evening, from Five Fishermen through to Alexander Keith''s Brewery.', " +
                "'[[-63.575366,44.6479],[-63.574066,44.645901],[-63.574539,44.647418],[-63.572715,44.647193],[-63.579605,44.647489],[-63.580597,44.64016],[-63.571571,44.643001],[-63.572745,44.643428],[-63.57123,44.64126],[-63.570818,44.64038],[-63.570119,44.644471]]', " +
                "4560.0, 55)")

    }
}