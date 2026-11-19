package com.example.movie.screen.verification.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.movie.R
import com.example.movie.ui.theme.Gray2A
import com.example.movie.ui.theme.Gray3D
import com.example.movie.ui.theme.Red21

@Composable
fun VerificationBox() {
    Row(modifier = Modifier, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
        OtpDigitBox("7")
        OtpDigitBox("4")
        OtpDigitBox("5")
        OtpDigitBox("8")
    }
}

@Composable
fun OtpDigitBox(num: String) {
    Box(
        modifier = Modifier
            .width(72.dp)
            .height(64.dp)
            .background(Gray2A, shape = RoundedCornerShape(14.dp))
            .border(
                width = 1.dp, color = Gray3D, shape = RoundedCornerShape(14.dp)
            ), contentAlignment = Alignment.Center
    ) {
        Text(text = num, fontSize = 24.sp, fontWeight = FontWeight.W700, color = Color.White)
    }
}

@Composable
fun BackButton(text: String, onClick: () -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = onClick, modifier = Modifier) {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.back_button),
                contentDescription = "back_button",
                tint = Color.Unspecified
            )
        }
        Spacer(Modifier.width(16.dp))
        Text(text = text, fontSize = 20.sp, fontWeight = FontWeight.W700, color = Color.White)
    }
}

@Composable
fun ResendText() {
    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = "Resend code in",
            fontSize = 15.sp,
            fontWeight = FontWeight.W400,
            color = Color.White
        )
        Text(
            text = "55",
            fontSize = 15.sp,
            fontWeight = FontWeight.W400,
            color = Red21
        )
        Text(
            text = "s",
            fontSize = 15.sp,
            fontWeight = FontWeight.W400,
            color = Color.White
        )
    }
}