package com.example.project1

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.project1.ui.theme.Project1Theme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val launcher =
            registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
                val favorite = result.data?.getStringExtra("favoriteAffirmation")
                if (!favorite.isNullOrBlank()) {
                    Toast.makeText(this, "Saved: $favorite", Toast.LENGTH_LONG).show()
                }
            }

        setContent {
            Project1Theme {
                MainScreen(
                    onAffirmMe = { name ->
                        val intent = Intent(this, AffirmationActivity::class.java)
                        intent.putExtra("userName", name)
                        launcher.launch(intent)
                    }
                )
            }
        }
    }
}


@Composable
fun MainScreen(onAffirmMe: (String) -> Unit) {
    val context = LocalContext.current
    var name by remember { mutableStateOf("") }

    val bg = Color(0xFF1E1E1E)
    val pink = Color(0xFFB63A63)
    val lightPink = Color(0xFFFFC1D6)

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

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = "Enter name to receive\n\ndaily affirmation:",
                fontSize = 40.sp,
                color = pink,
                fontFamily = FontFamily.Cursive,
                modifier = Modifier.fillMaxWidth(),
                lineHeight = 26.sp,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(28.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth(0.85f)
                    .clip(RoundedCornerShape(30.dp))
                    .background(Color(0xFF7C2543))
                    .border(2.dp, pink, RoundedCornerShape(30.dp))
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            ) {
                TextField(
                    value = name,
                    onValueChange = { name = it },
                    placeholder = {
                        Text(
                            "Name:",
                            color = Color(0xFFFFFFFF),
                            fontSize = 20.sp,
                            fontFamily = FontFamily.Cursive
                        )
                    },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        cursorColor = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(Modifier.height(16.dp))

            PinkButton(
                text = "Affirm me",
                onClick = {
                    if (name.isBlank()) {
                        Toast.makeText(context, "Please enter your name", Toast.LENGTH_SHORT).show()
                    } else {
                        onAffirmMe(name.trim())
                    }
                },
                modifier = Modifier.padding(horizontal = 28.dp, vertical = 10.dp)
            )

            Spacer(modifier = Modifier.weight(1f))
        }
    }
}
