package com.example.project1

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.project1.ui.theme.Project1Theme

class AffirmationActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val name = intent.getStringExtra("userName") ?: "Friend"

        setContent {
            Project1Theme {
                AffirmationScreen(
                    userName = name,
                    onSave = { favorite ->
                        val data = Intent().putExtra("favoriteAffirmation", favorite)
                        setResult(Activity.RESULT_OK, data)
                        finish()
                    },
                    onBack = { finish() }
                )
            }
        }
    }
}

@Composable
fun AffirmationScreen(
    userName: String,
    onSave: (String) -> Unit,
    onBack: () -> Unit
) {
    val bg = Color(0xFF1E1E1E)
    val pink = Color(0xFFB63A63)
    val lightPink = Color(0xFFFFC1D6)


    fun randomAffirmation(): String {
        return when ((1..5).random()) {
            1 -> "You are capable of amazing things."
            2 -> "You are learning and growing every day."
            3 -> "You deserve good things."
            4 -> "Small steps still move you forward."
            else -> "You are stronger than you think."
        }
    }

    var currentAffirmation by remember { mutableStateOf(randomAffirmation()) }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(bg)
            .statusBarsPadding()
            .padding(12.dp)
            .border(1.dp, pink, RoundedCornerShape(18.dp))
            .padding(18.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Daily uplift",
                fontSize = 40.sp,
                color = lightPink,
                fontFamily = FontFamily.Cursive
            )

            Spacer(Modifier.height(22.dp))

            Image(
                painter = painterResource(R.drawable.heart),
                contentDescription = "Heart Icon",
                modifier = Modifier.size(44.dp)
            )

            Spacer(Modifier.height(14.dp))

            Text(
                text = "Hello \"$userName\"",
                fontSize = 22.sp,
                color = Color.White,
                fontFamily = FontFamily.Cursive
            )

            Spacer(Modifier.height(18.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(320.dp)
                    .clip(RoundedCornerShape(28.dp))
                    .background(pink)
                    .padding(18.dp)
            ) {
                Column {
                    Text(
                        text = "Affirmation of the day....",
                        fontSize = 20.sp,
                        color = lightPink,
                        fontFamily = FontFamily.Cursive
                    )

                    Spacer(Modifier.height(18.dp))

                    Text(
                        text = currentAffirmation,
                        fontSize = 24.sp,
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(Modifier.height(18.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                PinkButton("New") {
                    currentAffirmation = randomAffirmation()
                }

                PinkButton("Save") {
                    onSave(currentAffirmation)
                }

                PinkButton("Back") {
                    onBack()
                }
            }
        }
    }
}
