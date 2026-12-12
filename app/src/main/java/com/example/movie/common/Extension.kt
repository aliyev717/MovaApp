package com.example.movie.common

import com.example.movie.data.model.MovieDetailDTO
import com.example.movie.data.model.MoviesDTO

private const val IMAGE_BASE_URL = "https://image.tmdb.org/t/p/w500"
val MoviesDTO.posterUrl: String
    get() = "$IMAGE_BASE_URL${posterPath.orEmpty()}"

val MoviesDTO.backdropUrl: String
    get() = "$IMAGE_BASE_URL${backdropPath ?: posterPath.orEmpty()}"

val MovieDetailDTO.backdropUrl: String
    get() = "$IMAGE_BASE_URL${backdropPath ?: posterPath.orEmpty()}"