package com.example.etemovie.data.remote

import com.google.gson.annotations.SerializedName

data class Movie(
    @SerializedName("id") val id: Int,
    @SerializedName("title") val title: String,
    @SerializedName("poster_url") val posterUrl: String,
    @SerializedName("rating") val rating: Double,
    @SerializedName("description") val description: String = "No description available for this title."
)
