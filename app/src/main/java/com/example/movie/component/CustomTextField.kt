package com.example.movie.component

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.movie.ui.theme.Gray2A
import com.example.movie.ui.theme.Gray7F

@Composable
fun CustomTextField(
    text: String,
    @DrawableRes icon: Int,
    onValueChange: (String) -> Unit,
    name: String,
    isPassword: Boolean = false,
    isPassWordVisible: Boolean = false,
    onTogglePasswordVisiblity: (() -> Unit)? = null
) {
    val placeHolderColor = Gray7F

    OutlinedTextField(
        value = text,
        onValueChange = { onValueChange(it) },
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        visualTransformation = if (isPassword && !isPassWordVisible) {
            PasswordVisualTransformation()
        } else {
            VisualTransformation.None
        },
        placeholder = {
            Text(
                text = name,
                fontSize = 16.sp,
                fontWeight = FontWeight.W400,
                color = placeHolderColor
            )
        },
        leadingIcon = {
            Icon(
                imageVector = ImageVector.vectorResource(icon),
                contentDescription = "",
                tint = Color.Unspecified
            )
        },
        trailingIcon = if (isPassword && onTogglePasswordVisiblity != null) {
            {
                IconButton(onClick = onTogglePasswordVisiblity) {
                    Icon(
                        imageVector = if (isPassWordVisible) {
                            Icons.Filled.Visibility
                        } else {
                            Icons.Filled.VisibilityOff
                        },
                        contentDescription = null,
                        tint = Gray7F
                    )
                }
            }
        } else null,
        shape = RoundedCornerShape(16.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = Gray2A,
            unfocusedContainerColor = Gray2A,
            focusedBorderColor = Gray2A,
            unfocusedBorderColor = Gray2A,
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White
        )
    )
}