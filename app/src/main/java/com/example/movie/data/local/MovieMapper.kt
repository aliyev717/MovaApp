package com.example.movie.data.local

import com.example.movie.data.model.MoviesDTO

fun MoviesDTO.toEntity(): MovieEntity? {

    val movieId = id ?: return null

    return MovieEntity(
        id = movieId,
        title = this.title ?: "",
        posterPath = this.posterPath,
        voteAverage = this.voteAverage ?: 0.0,
        addedAt = System.currentTimeMillis(),
    )
}

fun MovieEntity.toDTO(): MoviesDTO {

    return MoviesDTO(
        adult = null,
        backdropPath = null,
        genreIds = null,
        id = id,
        originalLanguage = null,
        originalTitle = null,
        overview = null,
        popularity = null,
        posterPath = posterPath,
        releaseDate = null,
        softcore = null,
        title = title,
        video = null,
        voteAverage = voteAverage,
        voteCount = null
    )

}

