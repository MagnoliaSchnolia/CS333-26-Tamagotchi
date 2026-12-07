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
import androidx.compose.foundation.shape.AbsoluteCutCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Card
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

//import com.example.shopmenu.ui.theme.ShopMenuTheme

/*class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ShopMenuTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ShopLayout(
                        name = "Player",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}*/

@Composable
fun ShopLayout(navController: NavController, name: String, modifier: Modifier = Modifier) {

    var money = 0
    var toOptions = 0
    var toMain = 0

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()) {
        Spacer(modifier = Modifier.height(120.dp))

        //Header
        Row(modifier = Modifier.fillMaxWidth()) {
            Button(
                onClick = { toMain = 1 },
                shape = AbsoluteCutCornerShape(percent = 50),
                modifier = Modifier.padding(horizontal = 50.dp),
                colors = ButtonColors(
                    containerColor = Color.Magenta,
                    contentColor = Color.Black,
                    disabledContainerColor = Color.DarkGray,
                    disabledContentColor = Color.Black

                )
            ) { Text(text = " To Pet ") }

            Button(
                onClick = { toOptions = 1 },
                shape = AbsoluteCutCornerShape(percent = 50),
                modifier = Modifier.padding(horizontal = 50.dp),
                colors = ButtonColors(
                    containerColor = Color.Magenta,
                    contentColor = Color.Black,
                    disabledContainerColor = Color.DarkGray,
                    disabledContentColor = Color.Black

                )
            ) { Text(text = " Options ") }
            Button(
                onClick = { toMain = 1 },
                shape = AbsoluteCutCornerShape(percent = 50),
                modifier = Modifier.padding(horizontal = 50.dp),
                colors = ButtonColors(
                    containerColor = Color.Magenta,
                    contentColor = Color.Black,
                    disabledContainerColor = Color.DarkGray,
                    disabledContentColor = Color.Black
                )
            ) { Text(text = ">> Exit <<") }
            Text (text = "Total Coins:")
        }
        Text(text = "The Shop")
        Spacer(modifier = Modifier.height(160.dp))

        //Shop keep Image
        //added after project functions.

        //mainLayout
        Column() {
            Row() {
                Card { }
                (Column() {
                    //image
                    Text(text = "Food")
                    Text(text = "Price")
                })
                Card { }
                (Column() {
                    //image
                    Text(text = "Water")
                    Text(text = "Price")
                })
                Card { }
                (Column() {
                    //image
                    Text(text = "Energy Pellet")
                    Text(text = "Price")
                })
            }
            Row() {
                Card { }
                (Column() {
                    //image
                    Text(text = "pet01 name01")
                    Text(text = "pet01 stat01")
                    Text(text = "pet01 stat02")
                    Text(text = "pet01 stat03")
                    Text(text = "pet01 stat04")
                })
                Card { }
                (Column() {
                    //image
                    Text(text = "pet02 name01")
                    Text(text = "pet02 stat01")
                    Text(text = "pet02 stat02")
                    Text(text = "pet02 stat03")
                    Text(text = "pet02 stat04")
                })
                Card { }
                (Column() {
                    //image
                    Text(text = "pet03 name01")
                    Text(text = "pet03 stat01")
                    Text(text = "pet03 stat02")
                    Text(text = "pet03 stat03")
                    Text(text = "pet03 stat04")
                })
            }
            Row() {
                Card { }
                (Column() {
                    //image
                    Text(text = "pet04 name01")
                    Text(text = "pet04 stat01")
                    Text(text = "pet04 stat02")
                    Text(text = "pet04 stat03")
                    Text(text = "pet04 stat04")
                })
                Card { }
                (Column() {
                    //image
                    Text(text = "pet05 name01")
                    Text(text = "pet05 stat01")
                    Text(text = "pet05 stat02")
                    Text(text = "pet05 stat03")
                    Text(text = "pet05 stat04")
                })
                Card { }
                (Column() {
                    //image
                    Text(text = "pet06 name01")
                    Text(text = "pet06 stat01")
                    Text(text = "pet06 stat02")
                    Text(text = "pet06 stat03")
                    Text(text = "pet06 stat04")
                })
            }
        }
        Spacer(modifier = Modifier.height(20.dp))

    }
}