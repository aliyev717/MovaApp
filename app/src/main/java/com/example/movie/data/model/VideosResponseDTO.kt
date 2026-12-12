package com.example.movie.data.model


import com.google.gson.annotations.SerializedName

data class VideosResponseDTO(
    @SerializedName("id")
    val id: Int?,
    @SerializedName("results")
    val results: List<VideosDto?>?
)