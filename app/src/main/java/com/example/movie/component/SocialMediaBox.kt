package com.example.movie.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import com.example.movie.R
import com.example.movie.ui.theme.Gray2A
import com.example.movie.ui.theme.Gray3D

@Composable
fun SocialMediaBox() {
    Row(modifier = Modifier, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Box(
            modifier = Modifier
                .width(80.dp)
                .height(56.dp)
                .background(Gray2A, shape = RoundedCornerShape(16.dp))
                .border(
                    width = 1.dp, color = Gray3D, shape = RoundedCornerShape(16.dp)
                ), contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.facebook_logo),
                contentDescription = "",
                tint = Color.Unspecified
            )
        }
        Box(
            modifier = Modifier
                .width(80.dp)
                .height(56.dp)
                .background(Gray2A, shape = RoundedCornerShape(16.dp))
                .border(
                    width = 1.dp, color = Gray3D, shape = RoundedCornerShape(16.dp)
                ), contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.google_logo),
                contentDescription = "",
                tint = Color.Unspecified
            )
        }
        Box(
            modifier = Modifier
                .width(80.dp)
                .height(56.dp)
                .background(Gray2A, shape = RoundedCornerShape(16.dp))
                .border(
                    width = 1.dp, color = Gray3D, shape = RoundedCornerShape(16.dp)
                ), contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.apple_logo),
                contentDescription = "",
                tint = Color.Unspecified
            )
        }
    }
}