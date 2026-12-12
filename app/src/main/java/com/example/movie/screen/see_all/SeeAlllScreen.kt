package com.example.movie.screen.see_all

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.movie.component.FIlterBar
import com.example.movie.component.MovieCardItem
import com.example.movie.ui.theme.Gray20


@Composable
fun SeeAllScreen(state: SeeAllUiState, event: (SeeAllEvent) -> Unit) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Gray20)
            .padding(12.dp)
    ) {
        when {
            state.isLoading && state.movies.isEmpty() ->
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))

            state.errorMessage != null && state.movies.isEmpty() ->
                Text(
                    state.errorMessage,
                    color = Color.White,
                    modifier = Modifier.align(Alignment.Center)
                )

            else ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(color = Gray20)
                ) {

                    FIlterBar(listOf("Top 10 Global", "Action & Sci-Fi", "Family & Animation"))

                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        contentPadding = PaddingValues(12.dp),
                        modifier = Modifier.fillMaxSize(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    )
                    {
                        itemsIndexed(state.movies) { index, movie ->
                            MovieCardItem(
                                moviesDTO = movie,
                                rank = index + 1,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .aspectRatio(0.68f),
                                onBookMarkClick = {},
                                onMovieClick = {}
                            )
                        }
                    }
                }
        }
    }
}

