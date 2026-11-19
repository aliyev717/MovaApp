package com.example.movie.screen.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import com.example.movie.component.CustomButton
import com.example.movie.component.CustomTextButton
import com.example.movie.component.OrDivider
import com.example.movie.component.SocialMediaButton
import com.example.movie.ui.theme.Gray20

@Composable
fun AuthScreen(
    event: (AuthUiEvent) -> Unit,
    onBackClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Gray20)
            .padding(horizontal = 24.dp)
            .verticalScroll(
                rememberScrollState()
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {

        Spacer(Modifier.height(16.dp))

        IconButton(onClick = { onBackClick() }, modifier = Modifier.align(Alignment.Start)) {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.back_button),
                contentDescription = "back_button",
                tint = Color.Unspecified
            )
        }

        Spacer(Modifier.height(16.dp))

        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.movie_logo),
            contentDescription = "logo",
            tint = Color.Unspecified
        )

        Spacer(Modifier.height(32.dp))

        Text(
            text = "Let's you in",
            fontSize = 36.sp,
            fontWeight = FontWeight.W700,
            lineHeight = 40.sp,
            color = Color.White,
        )

        Spacer(Modifier.height(20.dp))

        SocialMediaButton(
            onClick = {},
            icon = R.drawable.facebook_logo,
            text = "Continue with Facebook"
        )
        Spacer(Modifier.height(8.dp))

        SocialMediaButton(
            onClick = {},
            icon = R.drawable.google_logo,
            text = "Continue with Google"
        )

        Spacer(Modifier.height(8.dp))

        SocialMediaButton(
            onClick = {},
            icon = R.drawable.apple_logo,
            text = "Continue with Apple"
        )

        Spacer(Modifier.height(16.dp))

        OrDivider("or")

        Spacer(Modifier.height(16.dp))

        CustomButton(
            onClick = { event(AuthUiEvent.SignInClick) },
            text = "Sign in with password"
        )

        Spacer(Modifier.height(36.dp))

        CustomTextButton(
            onClick = { event(AuthUiEvent.SignUpClick) },
            text = "Don't have an account?",
            signText = "Sign up"
        )
    }
}

