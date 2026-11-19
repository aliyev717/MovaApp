package com.example.movie.screen.onboard

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.movie.R
import com.example.movie.ui.theme.Red21
import com.example.movie.ui.theme.WhiteE5

@Composable
fun OnBoardScreen(event: (OnBoardEvent) -> Unit) {

    val liberationSans = FontFamily(
        Font(R.font.liberation_sans_regular, FontWeight.Normal),
        Font(R.font.liberation_sans_bold, FontWeight.Bold)
    )

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(R.drawable.background_posters_grid),
            contentDescription = "background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colorStops = arrayOf(
                            0.0f to Color.Black.copy(alpha = 0.3f),
                            0.45f to Color.Transparent,
                            0.75f to Color.Black.copy(alpha = 0.85f),
                            1.0f to Color.Black
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = 28.dp,
                    top = 16.dp, end = 28.dp, bottom = 40.dp
                ), horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(Modifier.weight(1f))

            Text(
                text = "Welcome to Mova",
                fontFamily = liberationSans,
                fontSize = 30.sp,
                lineHeight = 36.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(Modifier.height(12.dp))

            Text(
                text = "The best movie streaming app of the century to make your days great!",
                fontFamily = liberationSans,
                fontSize = 14.sp,
                lineHeight = 22.75.sp,
                fontWeight = FontWeight.Normal,
                color = WhiteE5.copy(alpha = 0.9f),
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(32.dp))

            Row(modifier = Modifier, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Box(
                    modifier = Modifier
                        .width(32.dp)
                        .height(8.dp)
                        .background(Red21, shape = CircleShape)
                )
                Box(
                    modifier = Modifier
                        .width(8.dp)
                        .height(8.dp)
                        .background(color = Color.White.copy(alpha = 0.7f), shape = CircleShape)
                )
                Box(
                    modifier = Modifier
                        .width(8.dp)
                        .height(8.dp)
                        .background(color = Color.White.copy(alpha = 0.7f), shape = CircleShape)
                )
            }

            Spacer(Modifier.height(32.dp))

            Button(
                onClick = { event(OnBoardEvent.StartClick) },
                shape = RoundedCornerShape(9999.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Red21),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text(
                    text = "Get Started",
                    fontFamily = liberationSans,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color.White
                )
            }
        }
    }
}