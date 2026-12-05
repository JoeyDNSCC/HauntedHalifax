package com.example.hauntedhalifax.data

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity
data class Favourite(
    @PrimaryKey val placeId: Int
)