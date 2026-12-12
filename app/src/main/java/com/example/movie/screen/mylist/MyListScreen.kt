package com.example.movie.screen.mylist

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.movie.component.FIlterBar
import com.example.movie.component.MovieCardItem
import com.example.movie.data.model.MoviesDTO
import com.example.movie.ui.theme.Gray20

@Composable
fun MyListScreen(
    state: MyListUiState,
    event: (MyListEvent) -> Unit,
    onExploreClick: () -> Unit,
    onMovieClick: (Int) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Gray20)
    ) {
        when {
            state.isLoading ->
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))

            state.errorMessage != null && state.movies.isEmpty() ->
                Text(
                    text = state.errorMessage,
                    color = Color.White,
                    modifier = Modifier.align(Alignment.Center)
                )

            state.movies.isEmpty() ->
                MyListEmptyState(onExploreClick = onExploreClick)

            else ->
                MyListContent(
                    movies = state.movies,
                    event = event,
                    onMovieClick = onMovieClick
                )
        }
    }
}

@Composable
private fun MyListEmptyState(onExploreClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Outlined.BookmarkBorder,
            contentDescription = null,
            tint = Color.Gray,
            modifier = Modifier.size(96.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Your List is Empty",
            color = Color(0xFFE50914),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "It seems that you haven't added any movies to the list",
            color = Color.Gray,
            fontSize = 14.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onExploreClick,
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE50914))
        ) {
            Icon(
                imageVector = Icons.Outlined.Explore,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Explore Movies", color = Color.White)
        }
    }
}

@Composable
private fun MyListContent(
    movies: List<MoviesDTO>,
    event: (MyListEvent) -> Unit,
    onMovieClick: (Int) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {

        FIlterBar(listOf("All Categories", "Movie", "TV Series"))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(12.dp),
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(movies) { movie ->
                MovieCardItem(
                    moviesDTO = movie,
                    isBookmarked = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(0.68f),
                    onBookMarkClick = {
                        movie.id?.let { event(MyListEvent.DeleteMovie(it)) }
                    },
                    onMovieClick = onMovieClick
                )
            }
        }
    }
}