package com.example.movie.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.movie.R
import com.example.movie.ui.theme.Gray20

@Composable
fun CustomTopBar(
    text: String,
    onSearchClick: () -> Unit = {},
    onNotificationClick: () -> Unit = {},
    onProfileClick: () -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = Gray20)
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Play ikonu
        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.top_bar_item),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = Modifier.size(36.dp)
        )

        Spacer(modifier = Modifier.width(8.dp))

        // Home yazısı
        Text(
            text = text,
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium
        )

        Spacer(modifier = Modifier.weight(1f))

        // Sağdakı 3 ikon (Search, Notification, Profile)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(21.dp)
        ) {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.search_logo),
                contentDescription = "Search",
                tint = Color.White,
                modifier = Modifier
                    .size(24.dp)
                    .clickable { onSearchClick() }
            )

            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.notification_logo),
                contentDescription = "Notification",
                tint = Color.White,
                modifier = Modifier
                    .size(24.dp)
                    .clickable { onNotificationClick() }
            )

            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.profile_logo),
                contentDescription = "Profile",
                tint = Color.Unspecified,
                modifier = Modifier
                    .size(32.dp)
                    .clickable { onProfileClick() }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewTopBar() {
    CustomTopBar(
        text = "",
        onSearchClick = {},
        onProfileClick = {},
        onNotificationClick = {}
    )
}


