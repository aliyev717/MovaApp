package com.example.movie.screen.verification

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.movie.component.CustomButton
import com.example.movie.screen.verification.component.BackButton
import com.example.movie.screen.verification.component.ResendText
import com.example.movie.screen.verification.component.VerificationBox
import com.example.movie.ui.theme.Gray20
import com.example.movie.ui.theme.WhiteEB

@Composable
fun VerificationScreen(event: (VerifyEvent) -> Unit, onBackClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Gray20)
            .padding(horizontal = 24.dp)
            .systemBarsPadding(), horizontalAlignment = Alignment.CenterHorizontally
    ) {

        BackButton("Forgot Password", { onBackClick() })
        Spacer(Modifier.fillMaxHeight(0.12f))

        Text(
            text = "Code has been send to +1 111 ******99",
            fontSize = 15.sp,
            fontWeight = FontWeight.W400,
            color = WhiteEB,
        )

        Spacer(Modifier.height(40.dp))
        VerificationBox()
        Spacer(Modifier.height(44.dp))
        ResendText()
        Spacer(Modifier.weight(1f))
        CustomButton(onClick = { event(VerifyEvent.OnVerifyClick) }, "Verify")
        Spacer(Modifier.height(24.dp))
    }
}
