package com.example.movie.data.model


import com.google.gson.annotations.SerializedName

data class PersonCreditDTO(
    @SerializedName("cast")
    val cast: List<CastX>?,
    @SerializedName("crew")
    val crew: List<CrewX>?,
    @SerializedName("id")
    val id: Int?
)