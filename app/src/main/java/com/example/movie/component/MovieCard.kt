package com.example.movie.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.BookmarkBorder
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.movie.common.posterUrl
import com.example.movie.data.model.MoviesDTO
import com.example.movie.ui.theme.Gray20
import java.util.Locale

@Composable
fun MovieCardItem(
    moviesDTO: MoviesDTO? = null,
    modifier: Modifier = Modifier,
    rank: Int? = null,
    isBookmarked: Boolean = false,
    onBookMarkClick: () -> Unit,
    onMovieClick: (Int) -> Unit,
) {
    val formattedRating =
        moviesDTO?.voteAverage?.let { String.format(Locale.US, "%.1f", it) } ?: "0.0"

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(color = Gray20)
            .clickable(onClick = { moviesDTO?.id?.let { onMovieClick(it) } }),
    ) {
        AsyncImage(
            model = moviesDTO?.posterUrl,
            contentDescription = moviesDTO?.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Box(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(8.dp)
                .background(
                    color = Color(0xFFE50914),
                    shape = RoundedCornerShape(6.dp)
                )
                .padding(horizontal = 8.dp, vertical = 4.dp)
        ) {
            Text(
                text = formattedRating,
                color = Color.White,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(8.dp)
                .size(32.dp)
                .background(color = Color.Black.copy(alpha = 0.5f), shape = CircleShape)
                .clickable { onBookMarkClick() },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                contentDescription = "save",
                tint = Color.White,
                modifier = Modifier.size(18.dp)
            )
        }

        if (rank != null) {
            Box(
                modifier = Modifier
                    .align(Alignment.Center)
                    .fillMaxWidth()
                    .height(60.dp)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent, Color.Black.copy(alpha = 0.85f)
                            )
                        )
                    )
            )

            Text(
                text = "#$rank",
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(horizontal = 10.dp, vertical = 8.dp)
            )
        }
    }
}