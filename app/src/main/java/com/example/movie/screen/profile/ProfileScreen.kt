package com.example.movie.screen.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import com.example.movie.R
import com.example.movie.screen.profile.component.ProfileTextField
import com.example.movie.screen.verification.component.BackButton
import com.example.movie.ui.theme.Gray20
import com.example.movie.ui.theme.Gray3F
import com.example.movie.ui.theme.Gray7F
import com.example.movie.ui.theme.Red21

@Composable
fun ProfileScreen(
    event: (ProfileEvent) -> Unit,
    onBackClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Gray20)
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        BackButton("Fill Your Profile", onClick = { onBackClick() })
        Spacer(Modifier.height(24.dp))

        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.profile_icon),
            contentDescription = "logo",
            tint = Color.Unspecified,
            modifier = Modifier.size(120.dp)
        )
        Spacer(Modifier.height(32.dp))

        ProfileTextField("Full Name")

        Spacer(Modifier.height(20.dp))

        ProfileTextField("Nickname")

        Spacer(Modifier.height(20.dp))

        ProfileTextField(text = "Email", trailingIcon = {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.email_logo),
                contentDescription = "email_logo",
                tint = Color.Unspecified
            )
        })

        Spacer(Modifier.height(20.dp))

        ProfileTextField(text = "Phone Number", leadingIcon = {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.usa_flag),
                contentDescription = "usa_flag",
                tint = Color.Unspecified
            )
        })

        Spacer(Modifier.height(20.dp))

        ProfileTextField(text = "Gender", trailingIcon = {
            Icon(
                imageVector = Icons.Default.KeyboardArrowDown,
                contentDescription = "gender_arrow",
                tint = Gray7F
            )
        })

        Spacer(Modifier.weight(1f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Button(
                onClick = { event(ProfileEvent.OnSkipClick) },
                shape = RoundedCornerShape(9999.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Gray3F),
                modifier = Modifier
                    .height(56.dp)
                    .weight(1f)
            ) {
                Text(text = "Skip", color = Color.White)
            }
            Button(
                onClick = {},
                shape = RoundedCornerShape(9999.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Red21),
                modifier = Modifier
                    .height(56.dp)
                    .weight(1f)
            ) {
                Text(text = "Continue", color = Color.White)
            }
        }
        Spacer(Modifier.height(36.dp))
    }
}