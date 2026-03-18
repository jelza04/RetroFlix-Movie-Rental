package com.example.etemovie.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "rentals")
data class Rental(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val movieId: Int,
    val title: String,
    val posterUrl: String,
    val rating: Double,
    val days: Int = 1,
    val pricePerDay: Double = 2.99
)
