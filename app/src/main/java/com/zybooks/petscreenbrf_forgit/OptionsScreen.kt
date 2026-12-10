package com.zybooks.petscreenbrf_forgit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.AbsoluteCutCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

//import com.example.optionsscreen.ui.theme.OptionsScreenTheme

/*class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OptionsScreenTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    OptionsLayout(
                        name = "Player",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}*/

@Composable
fun OptionsLayout(navController: NavController, name: String, modifier: Modifier = Modifier) {

    var sliderPositionOptionsMaster by remember { mutableStateOf(25f) }
    var sliderPositionOptionsSound by remember { mutableStateOf(25f) }
    var sliderPositionOptionsMusic by remember { mutableStateOf(25f) }
    var WipeMemory = 0

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()) {
        Spacer(modifier = Modifier.height(120.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            Button(
                onClick = { navController.navigate("shop-screen") },
                shape = AbsoluteCutCornerShape(percent = 50),
                modifier = Modifier.padding(horizontal = 50.dp),
                colors = ButtonColors(
                    containerColor = Color.Magenta,
                    contentColor = Color.Black,
                    disabledContainerColor = Color.DarkGray,
                    disabledContentColor = Color.Black

                )
            ) { Text(text = ">> Exit <<") }

            Text(
                text = "Options",
            )


        }
        Spacer(modifier = Modifier.height(120.dp))
        Column() {
            Text(
                text = "Master volume",
                modifier = Modifier.padding(horizontal = 50.dp)
            )
            Slider(
                value = sliderPositionOptionsMaster,
                onValueChange = { sliderPositionOptionsMaster = it },
                steps = 10,
                valueRange = 0f..100f,
                modifier = Modifier.padding(horizontal = 50.dp)
            )
            Text(
                text = sliderPositionOptionsMaster.toString(),
                modifier = Modifier.padding(horizontal = 50.dp)
            )
        }
        Spacer(modifier = Modifier.height(20.dp))
        Column() {
            Text(
                text = "SFX volume",
                modifier = Modifier.padding(horizontal = 50.dp)
            )
            Slider(
                value = sliderPositionOptionsSound,
                onValueChange = { sliderPositionOptionsSound = it },
                steps = 10,
                valueRange = 0f..100f,
                modifier = Modifier.padding(horizontal = 50.dp)
            )
            Text(
                text = sliderPositionOptionsSound.toString(),
                modifier = Modifier.padding(horizontal = 50.dp)
            )
        }
        Spacer(modifier = Modifier.height(20.dp))
        Column() {
            Text(
                text = "Music volume",
                modifier = Modifier.padding(horizontal = 50.dp)
            )
            Slider(
                value = sliderPositionOptionsMusic,
                onValueChange = { sliderPositionOptionsMusic = it },
                steps = 10,
                valueRange = 0f..100f,
                modifier = Modifier.padding(horizontal = 50.dp)
            )
            Text(
                text = sliderPositionOptionsMusic.toString(),
                modifier = Modifier.padding(horizontal = 50.dp)
            )
        }
        Spacer(modifier = Modifier.height(120.dp))
        Button(onClick = {WipeMemory = 1},
            shape = AbsoluteCutCornerShape(percent = 50),
            colors = ButtonColors(
                containerColor = Color.Magenta,
                contentColor = Color.Black,
                disabledContainerColor = Color.DarkGray,
                disabledContentColor = Color.Black)
        ) { Text(text = "Clear All Progress") }

    }
}