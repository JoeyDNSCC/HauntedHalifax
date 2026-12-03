package com.example.hauntedhalifax.data

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity
data class HauntedPlace(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val description: String,
    val latitude: Double?,
    val longitude: Double?,
    val address: String,
    val website: String?,
    val imageName: String
)