package com.example.movie.screen.home.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.movie.component.MovieCardItem
import com.example.movie.data.model.MoviesDTO

@Composable
fun MovieRow(
    header: String,
    footer: String,
    movies: List<MoviesDTO>,
    onSeeAllClick: () -> Unit,
    onMovieClick: (Int) -> Unit
) {
    Column {
        SectionHeader(
            header = header,
            footer = footer,
            onFooterClick = onSeeAllClick
        )

        Spacer(Modifier.height(12.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(movies) { item ->
                MovieCardItem(
                    item,
                    modifier = Modifier
                        .width(130.dp)
                        .height(190.dp),
                    rank = null,
                    onBookMarkClick = {},
                    onMovieClick = onMovieClick
                )
            }
        }
    }
}