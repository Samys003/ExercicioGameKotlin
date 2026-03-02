package com.aulasandroid.gameapp

import android.os.Bundle
import android.text.Layout
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aulasandroid.gameapp.ui.theme.GameappTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GameappTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    StartScreen(modifier = Modifier.padding(innerPadding))
                    //GameOverScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun StartScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .background(Color.Black)
            .fillMaxSize()


    ) {
        Row(
            modifier = modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Score: 0050",
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            Row(
                modifier = Modifier,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    modifier = Modifier,
                    text = "Lives:",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                )
                    AndroidImage(
                        modifier = Modifier
                            .size(15.dp),
                        color = Color.Green
                    )
                    AndroidImage(
                        modifier = Modifier
                            .size(15.dp),
                        color = Color.Green
                    )
                    AndroidImage(
                        modifier = Modifier
                            .size(15.dp),
                        color = Color.Green
                    )

            }

        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                AndroidImage(
                    modifier = Modifier
                        .size(65.dp),
                    color = Color.Green
                )
                AndroidImage(
                    modifier = Modifier
                        .size(65.dp),
                    color = Color.Red
                )
                AndroidImage(
                    modifier = Modifier
                        .size(65.dp),
                    color = Color.Blue
                )
                AndroidImage(
                    modifier = Modifier
                        .size(65.dp),
                    color = Color.Yellow
                )
                AndroidImage(
                    modifier = Modifier
                        .size(65.dp),
                    color = Color.Green
                )
            }
            Column(
                modifier = Modifier,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Player (
                    modifier = Modifier
                        .size(70.dp)
                        .padding(5.dp),
                    color = Color.Blue

                )
                Text(
                    modifier = Modifier
                        .background(Color(0x7AFFFFFF))
                        .fillMaxWidth()
                        .padding(7.dp),
                    text = "PRESS START",
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }


}

@Composable
fun GameOverScreen(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {

        Row(modifier = modifier) {
            AndroidImage(
                modifier = Modifier
                    .size(70.dp),
                color = Color.Green
            )
            AndroidImage(
                modifier = Modifier
                    .size(70.dp),
                color = Color.Red
            )
            AndroidImage(
                modifier = Modifier
                    .size(70.dp),
                color = Color.Blue
            )
            AndroidImage(
                modifier = Modifier
                    .size(70.dp),
                color = Color.Yellow
            )
        }
        Text( modifier = Modifier,
        text = "GAME OVER",
        color = Color.White,
            fontSize = 70.sp,
        fontWeight = FontWeight.Bold,
        )
    }
}


@Composable
fun AndroidImage(modifier: Modifier = Modifier, color: Color) {
    Image(
        modifier = modifier,
        painter = painterResource(R.drawable.baseline_android_24),
        contentDescription = "lifeAndroid",
        colorFilter = ColorFilter.tint(color)
    )
}

@Composable
fun Player (modifier: Modifier = Modifier, color: Color) {
    Image(
        modifier = modifier,
        painter = painterResource(R.drawable.outline_adb_24),
        contentDescription = "lifeAndroid",
        colorFilter = ColorFilter.tint(color)
    )
}
