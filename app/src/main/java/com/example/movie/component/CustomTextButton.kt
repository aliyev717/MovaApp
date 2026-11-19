package com.example.movie.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.movie.ui.theme.Red21


@Composable
fun CustomTextButton(
    onClick: () -> Unit,
    text: String,
    signText: String
) {
    TextButton(onClick = onClick) {
        Row(
            modifier = Modifier,
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = text,
                fontSize = 14.sp,
                fontWeight = FontWeight.W400,
                color = Color(0xFF9CA3AF)
            )
            Text(
                text = signText,
                fontSize = 14.sp,
                fontWeight = FontWeight.W600,
                color = Red21
            )
        }
    }
}
