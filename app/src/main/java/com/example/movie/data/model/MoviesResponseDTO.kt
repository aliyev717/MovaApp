package com.example.movie.data.model


import com.google.gson.annotations.SerializedName

data class MoviesResponseDTO(
    @SerializedName("page")
    val page: Int?,
    @SerializedName("results")
    val results: List<MoviesDTO?>?,
    @SerializedName("total_pages")
    val totalPages: Int?,
    @SerializedName("total_results")
    val totalResults: Int?
)