package com.example.movie.screen.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.movie.data.model.MoviesDTO
import com.example.movie.screen.home.component.MovieRow
import com.example.movie.ui.theme.Gray20
import com.example.movie.ui.theme.Purple83


@Composable
fun HomeScreen(
    state: HomeUiState,
    onSeeAllClick1: () -> Unit,
    onSeeAllClick2: () -> Unit,
    onClick: () -> Unit,
    onMovieClick: (Int) -> Unit
) {

    val featuredMovie = state.topRatedMovies.firstOrNull()


    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Gray20)
            .padding(12.dp)
    ) {
        if (state.isLoading && state.popularMovies.isEmpty() && state.nowPlayingMovies.isEmpty()) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        } else if (state.errorMessage != null && state.popularMovies.isEmpty() && state.nowPlayingMovies.isEmpty()) {
            Text(
                text = state.errorMessage,
                color = Color.White,
                modifier = Modifier.align(Alignment.Center)
            )
        } else {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
            ) {
                //CustomTopBar("Home", onNotificationClick = {onClick()})
                Spacer(Modifier.height(12.dp))
                featuredMovie?.let { FeaturedBanner(it) }
                Spacer(Modifier.height(24.dp))
                MovieRow(
                    "Top 10 Movies This Week",
                    "See all",
                    state.popularMovies,
                    onSeeAllClick = onSeeAllClick1,
                    onMovieClick
                )
                Spacer(Modifier.height(24.dp))
                MovieRow(
                    "New Releases",
                    "See all",
                    state.nowPlayingMovies,
                    onSeeAllClick = onSeeAllClick2,
                    onMovieClick
                )
            }
        }
    }
}

@Composable
fun FeaturedBanner(movie: MoviesDTO) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(470.dp)
            .clip(RoundedCornerShape(12.dp))
    ) {
        AsyncImage(
            model = "https://image.tmdb.org/t/p/w780${movie.posterPath.orEmpty()}",
            contentDescription = movie.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Şəklin alt hissəsini qaraldan təbəqə
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(240.dp)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, Color(0xFF111319))
                    )
                )
        )

        // Film adı və düymələr
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
        ) {
            Text(
                text = movie.title.orEmpty(),
                color = Color.White,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(Modifier.height(4.dp))

            Text(
                text = movie.overview.orEmpty(),
                color = Purple83,
                fontSize = 16.sp,
                fontWeight = FontWeight.W400,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(Modifier.height(16.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(
                    onClick = { },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE50914)),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier.height(44.dp)
                ) {
                    Icon(Icons.Filled.PlayArrow, contentDescription = null, tint = Color.White)
                    Spacer(Modifier.width(4.dp))
                    Text("Play", color = Color.White)
                }

                Button(
                    onClick = { },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2A2A2A)),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier.height(44.dp)
                ) {
                    Icon(Icons.Filled.Add, contentDescription = null, tint = Color.White)
                    Spacer(Modifier.width(4.dp))
                    Text("My List", color = Color.White)
                }
            }
        }
    }
}