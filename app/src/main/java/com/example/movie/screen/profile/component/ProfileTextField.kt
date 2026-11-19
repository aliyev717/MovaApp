package com.example.movie.screen.profile.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.movie.ui.theme.Gray2A
import com.example.movie.ui.theme.Gray7F

@Composable
fun ProfileTextField(
    text: String,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingIcon: (@Composable () -> Unit)? = null
) {

    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedContainerColor = Gray2A,
        unfocusedContainerColor = Gray2A,
        focusedBorderColor = Gray2A,
        unfocusedBorderColor = Gray2A,
        focusedTextColor = Color.White,
        unfocusedTextColor = Color.White
    )

    OutlinedTextField(
        value = "", onValueChange = {},
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        colors = fieldColors,
        shape = RoundedCornerShape(16.dp),
        placeholder = {
            Text(
                text = text,
                fontSize = 14.sp,
                fontWeight = FontWeight.W400,
                color = Gray7F
            )
        },
        leadingIcon = leadingIcon,
        trailingIcon = trailingIcon
    )
}