
package com.seventeen.airplay

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            SeventeenApp()
        }
    }
}

@Composable
fun SeventeenApp() {
    var running by remember { mutableStateOf(false) }

    val background = Color(0xFF101522)
    val accent = Color(0xFF3987FF)

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(48.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "17",
                    fontSize = 76.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Text(
                    text = "AIRPLAY RECEIVER",
                    fontSize = 20.sp,
                    color = Color.LightGray
                )

                Spacer(modifier = Modifier.height(48.dp))

                Text(
                    text = if (running)
                        "Ожидание подключения iPhone"
                    else
                        "Телевизор готов к работе",
                    color = Color.White,
                    fontSize = 22.sp
                )

                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = { running = !running },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = accent
                    ),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .width(280.dp)
                        .height(60.dp)
                ) {
                    Text(
                        text = if (running)
                            "ОСТАНОВИТЬ"
                        else
                            "ЗАПУСТИТЬ",
                        fontSize = 18.sp
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Устройство: 17",
                    color = Color.LightGray,
                    fontSize = 16.sp
                )

                Text(
                    text = "Haier Android TV",
                    color = Color.Gray,
                    fontSize = 14.sp
                )
            }
        }
    }
}
