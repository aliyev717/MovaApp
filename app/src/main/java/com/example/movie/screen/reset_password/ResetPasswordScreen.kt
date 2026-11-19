package com.example.movie.screen.reset_password

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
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
import com.example.movie.component.CustomButton
import com.example.movie.component.RememberMeRow
import com.example.movie.screen.reset_password.component.PasswordTextField
import com.example.movie.screen.verification.component.BackButton
import com.example.movie.ui.theme.Gray20

@Composable
fun ResetPasswordScreen(
    state: ResetUiState,
    event: (ResetEvent) -> Unit,
    onBackClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Gray20)
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        BackButton("Create New Password", { onBackClick() })
        Spacer(Modifier.height(8.dp))
        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.password_screen_logo),
            contentDescription = "logo",
            tint = Color.Unspecified
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = "Create Your New Password",
            fontWeight = FontWeight.W700,
            fontSize = 18.sp,
            color = Color.White,
            modifier = Modifier.align(Alignment.Start)
        )
        Spacer(Modifier.height(16.dp))

        PasswordTextField(
            value = state.newPassword,
            onValueChange = { event(ResetEvent.OnUpdatePassword(it)) },
            isVisible = state.isPasswordVisible,
            onToggleVisibility = { event(ResetEvent.OnTogglePassword) }
        )
        Spacer(Modifier.height(16.dp))
        PasswordTextField(
            value = state.newPasswordAgain,
            onValueChange = { event(ResetEvent.OnUpdatePasswordAgain(it)) },
            isVisible = state.isPasswordAgainVisible,
            onToggleVisibility = { event(ResetEvent.OnTogglePasswordAgain) }
        )
        Spacer(Modifier.height(16.dp))
        RememberMeRow() { }

        Spacer(Modifier.weight(1f))
        CustomButton({ event(ResetEvent.OnContinueClick) }, "Continue")
        Spacer(Modifier.height(8.dp))
    }
}

