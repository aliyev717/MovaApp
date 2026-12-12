package com.example.movie.data.model


import com.google.gson.annotations.SerializedName

data class CommentsResponseModel(
    @SerializedName("id")
    val id: Int?,
    @SerializedName("page")
    val page: Int?,
    @SerializedName("results")
    val results: List<CommentsResponseModelItem?>?,
    @SerializedName("total_pages")
    val totalPages: Int?,
    @SerializedName("total_results")
    val totalResults: Int?
)