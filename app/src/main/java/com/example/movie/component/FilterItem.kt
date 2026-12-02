package com.example.movie.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.movie.R
import com.example.movie.ui.theme.Gray20


@Composable
fun FIlterBar(filters: List<String>, modifier: Modifier = Modifier.fillMaxWidth()) {
    LazyRow(
        modifier = modifier.padding(vertical = 8.dp),
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        itemsIndexed(filters) { index, title ->
            val isFirst = index == 0

            Text(
                text = if (isFirst) "$title •" else title,
                color = if (isFirst) Color.White else Color.Gray,
                fontSize = 14.sp,
                modifier = Modifier
                    .clip(CircleShape)
                    .background(if (isFirst) Color(0xFFE50914) else Color(0xFF1E1E24))
                    .padding(horizontal = 14.dp, vertical = 6.dp)
            )
        }
    }
}

@Composable
fun BackTopBar(text: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = Gray20)
            .statusBarsPadding(), verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onClick, modifier = Modifier) {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.back_button),
                contentDescription = "back_button",
                tint = Color.Unspecified
            )
        }
        Spacer(Modifier.width(16.dp))
        Text(text = text, fontSize = 20.sp, fontWeight = FontWeight.W700, color = Color.White)

        Spacer(modifier = Modifier.weight(1f))

        // Sağdakı 3 ikon (Search, Notification, Profile)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(21.dp)
        ) {

            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.share_button),
                contentDescription = "Share",
                tint = Color.White,
                modifier = Modifier
                    .size(24.dp)
            )

            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.profile_logo),
                contentDescription = "Profile",
                tint = Color.Unspecified,
                modifier = Modifier
                    .size(32.dp)

            )
        }
    }
}
