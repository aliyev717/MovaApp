package com.example.movie.data.local

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "my_list")
data class MovieEntity(
    @PrimaryKey
    val id: Int,
    val title: String,
    val posterPath: String?,
    val voteAverage: Double,
    val addedAt: Long
)