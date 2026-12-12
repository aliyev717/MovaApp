package com.example.movie.data.model


import com.google.gson.annotations.SerializedName

data class CastingDTO(
    @SerializedName("cast")
    val cast: List<Cast?>?,
    @SerializedName("crew")
    val crew: List<Crew?>?,
    @SerializedName("id")
    val id: Int?
)