package com.example.hauntedhalifax.data

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity
data class Route(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val description: String,
    val coordinates: String,
    val distance: Double, // meters
    val estimatedMinutes: Int
)