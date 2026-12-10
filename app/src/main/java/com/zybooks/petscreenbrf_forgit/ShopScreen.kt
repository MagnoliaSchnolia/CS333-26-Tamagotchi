package com.zybooks.petscreenbrf_forgit

import android.R.attr.padding
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.AbsoluteCutCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController


@Composable
fun ShopLayout(shopViewModel: ShopViewModelClass, navController: NavController, name: String, modifier: Modifier = Modifier) {

    val shopContents = shopViewModel.upgrades
    var money = 0

    //This code makes the top bar that allows for navigation.
    Box(modifier = modifier.fillMaxSize()) {
        Button(
            onClick = { navController.navigate("pet-screen") },
            modifier = Modifier
                .padding(16.dp)
                .align(Alignment.TopStart)
        ) {
            Text(text = "<")
        }

        Button(
            onClick = { navController.navigate("options-screen") },
            modifier = Modifier
                .padding(16.dp)
                .align(Alignment.TopCenter)
        ) {
            Text(text = "Options")
        }

        Button(
            onClick = { navController.navigate("lumber-screen/{workingPet}") },
            modifier = Modifier
                .padding(16.dp)
                .align(Alignment.TopEnd)
        ) {
            Text(text = ">")
        }
    }

    //This chunk of code creates the drawable assest for the shopkeeper.
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Text(
            "=-= THE SHOP =-=",
            modifier = Modifier.offset(y = 80.dp),
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold
        )
        Image(
            modifier = Modifier.offset(y = 100.dp),
            painter = painterResource(R.drawable.shopkeep),
            contentDescription = stringResource(R.string.shopkeeper)
        )

        //This chunk of code creates the list of avalaible purchaseables.
        LazyColumn(
            modifier = Modifier
                .width(200.dp)
                .heightIn(max = 300.dp)
        ) {
            items(shopContents) { shopItem ->
                ShopCard(
                    shopItem = shopItem,
                    modifier = Modifier
                )
            }
        }
    }
}

@Composable
fun ShopCard(shopItem: ShopModelClass, modifier: Modifier = Modifier) {
    val context = LocalContext.current

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = {
                }){
                Image(
                    painter = painterResource(shopItem.imageResourceId),
                    contentDescription = stringResource(shopItem.title),
                    modifier = Modifier
                        .size(32.dp)
                        .padding(2.dp)
                )
                // Text(stringResource(R.string.app_name))
            }
            Column() {
                Text( // item Name
                    text = stringResource(shopItem.title),
                    style = MaterialTheme.typography.displayMedium,
                    fontSize = 16.sp,
                    modifier = Modifier
                        .padding(start = 6.dp)
                )
                Text( // Item Description
                    text = stringResource(shopItem.description),
                    style = MaterialTheme.typography.displayMedium,
                    fontSize = 16.sp,
                    modifier = Modifier
                        .padding(start = 6.dp)
                )
            }
            Text ("Cost:") //ADD MONEY
        }
    }
}