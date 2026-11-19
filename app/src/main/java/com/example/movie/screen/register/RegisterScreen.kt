package com.example.movie.screen.register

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
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.movie.R
import com.example.movie.component.CustomButton
import com.example.movie.component.CustomTextButton
import com.example.movie.component.CustomTextField
import com.example.movie.component.OrDivider
import com.example.movie.component.RememberMeRow
import com.example.movie.component.SocialMediaBox
import com.example.movie.ui.theme.Gray20

@Composable
fun RegisterScreen(
    state: RegisterUiState,
    event: (RegisterEvent) -> Unit,
    onLoginClick: () -> Unit,
    onBackClick: () -> Unit
) {

    val LiberationSans = FontFamily(
        Font(R.font.liberation_sans_regular, FontWeight.Normal),
        Font(R.font.liberation_sans_bold, FontWeight.Bold)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Gray20)
            .padding(horizontal = 24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(Modifier.height(10.dp))

        IconButton(onClick = { onBackClick() }, modifier = Modifier.align(Alignment.Start)) {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.back_button),
                contentDescription = "back_button",
                tint = Color.Unspecified
            )
        }

        Spacer(Modifier.height(30.dp))

        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.movie_logo_3),
            contentDescription = "logo",
            tint = Color.Unspecified
        )

        Spacer(Modifier.height(16.dp))

        Text(
            text = "Create Your Account",
            fontSize = 30.sp,
            letterSpacing = (-0.75).sp,
            fontFamily = LiberationSans,
            fontWeight = FontWeight.W700,
            lineHeight = 36.sp,
            color = Color.White
        )

        Spacer(Modifier.height(32.dp))

        CustomTextField(
            text = state.email,
            name = "Email",
            onValueChange = {
                event(RegisterEvent.OnChangeEmail(it))
            },
            icon = R.drawable.email_logo
        )

        Spacer(Modifier.height(16.dp))

        CustomTextField(
            text = state.password,
            name = "Password",
            onValueChange = {
                event(RegisterEvent.OnChangePassword(it))
            },
            icon = R.drawable.password_icon,
            isPassword = true,
            isPassWordVisible = state.isPasswordVisible,
            onTogglePasswordVisiblity = {
                event(RegisterEvent.OnTogglePasswordVisibility)
            })
        Spacer(Modifier.height(16.dp))

        RememberMeRow() {}

        Spacer(Modifier.height(16.dp))

        CustomButton(
            onClick = { event(RegisterEvent.OnSignUp) },
            text = "Sign up",
            isLoading = state.isLoading
        )

        Spacer(Modifier.height(28.dp))

        OrDivider("or continue with")

        Spacer(Modifier.height(28.dp))

        SocialMediaBox()

        Spacer(Modifier.height(56.dp))

        CustomTextButton(
            onClick = { onLoginClick() },
            text = "Already have an account?",
            signText = "Sign In"
        )

    }
}