package com.example.movie.screen.notification

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.movie.component.FIlterBar
import com.example.movie.screen.notification.component.NotificationMovieCard
import com.example.movie.ui.theme.Gray20

@Composable
fun NotificationScreen(state: NotificationUiState) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Gray20)
            .padding(horizontal = 16.dp)
    ) {
        //SecondBackButton("Movie Details",{})
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(end = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            FIlterBar(
                filters = listOf("All", "Episodes", "Movies"),
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(8.dp))

            Row(
                modifier = Modifier.clickable { /* Mark read klik */ },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.DoneAll,
                    contentDescription = "Mark read",
                    tint = Color(0xFFE50914),
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "Mark read",
                    color = Color(0xFF9E9E9E),
                    fontSize = 13.sp,
                    maxLines = 1,
                    softWrap = false
                )
            }
        }
        Spacer(Modifier.height(16.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(state.movies) { item ->
                NotificationMovieCard(
                    item, {}
                )
            }
        }
    }
}


private fun formatReleaseDate(rawDate: String?): String {
    if (rawDate.isNullOrBlank()) return ""
    val parts = rawDate.split("-") // "2024-12-20" -> ["2024", "12", "20"]
    return if (parts.size == 3) "${parts[1]}/${parts[2]}/${parts[0]}" else rawDate
}