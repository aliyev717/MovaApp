package com.example.movie.screen.explore

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.movie.R
import com.example.movie.component.FIlterBar
import com.example.movie.component.MovieCardItem
import com.example.movie.ui.theme.Gray20
import com.example.movie.ui.theme.Purple83

@Composable
fun ExploreScreen(state: ExploreUiState, event: (ExploreEvent) -> Unit) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Gray20)
            .padding(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Gray20)
        ) {
            SearchRow(
                text = state.searchBox,
                onQueryChange = { event(ExploreEvent.OnChangeSearchBox(it)) })
            Spacer(Modifier.height(24.dp))
            FIlterBar(listOf("All Categories", "Sci-Fi & Action", "K-Drama"))
            Spacer(Modifier.height(12.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(12.dp),
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                when {
                    state.filteredMovies.isEmpty() -> {
                        item(span = { GridItemSpan(maxLineSpan) }) {
                            Text(
                                text = state.errorMessage.toString(),
                                modifier = Modifier.fillMaxWidth(),
                                textAlign = TextAlign.Center,
                                color = Color.Red
                            )
                        }
                    }

                    else -> {
                        itemsIndexed(state.filteredMovies) { index, movie ->
                            MovieCardItem(
                                moviesDTO = movie,
                                rank = null,
                                isBookmarked = movie.id in state.savedIds,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .aspectRatio(0.68f),
                                onMovieClick = {},
                                onBookMarkClick = { event(ExploreEvent.ToggleBookmark(movie)) }
                            )
                        }
                    }
                }

            }
        }
    }
}

@Composable
fun SearchRow(text: String, onQueryChange: (String) -> Unit) {
    Row(
        modifier = Modifier.padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        TextField(
            value = text,
            onValueChange = onQueryChange,
            modifier = Modifier
                .weight(1f)
                .height(56.dp),
            leadingIcon = {
                Icon(
                    imageVector = Icons.Outlined.Search,
                    contentDescription = "search",
                    tint = Purple83
                )
            },
            placeholder = {
                Text(
                    text = "Search",
                    color = Purple83,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.W500
                )
            },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color(0xFF1D1F26),
                unfocusedContainerColor = Color(0xFF1D1F26),
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                cursorColor = Purple83,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            )
        )

        Spacer(Modifier.width(8.dp))
        Box(
            modifier = Modifier
                .background(Color(0xFF1D1F26))
                .size(56.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.filter_icon),
                contentDescription = "", tint = Color.Unspecified
            )
        }
    }
}


