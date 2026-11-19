package com.example.movie.component

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun RememberMeRow(checked: Boolean = false, onCheckedChange: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(
            checked = checked,
            onCheckedChange = { onCheckedChange() },
            modifier = Modifier.size(16.dp),
            colors = CheckboxDefaults.colors(
                uncheckedColor = Color.White,
            )
        )
        Spacer(Modifier.width(8.dp))
        Text(
            text = "Remember me",
            fontSize = 14.sp,
            fontWeight = FontWeight.W600,
            color = Color.White
        )
    }
}